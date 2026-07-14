package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.Nullable;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.RCTEventEmitter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaiduMapView extends FrameLayout implements LifecycleEventListener {
  private final TextureMapView mapView;
  private final BaiduMap map;
  private final ThemedReactContext context;
  private final List<BaiduMapFeature> features = new ArrayList<>();
  private final Map<Marker, BaiduMapMarker> markerMap = new HashMap<>();

  private boolean loaded;
  private boolean destroyed;
  private boolean paused;
  private boolean showsUserLocation;
  private boolean handlePanDrag;
  private ReadableMap pendingRegion;
  private ReadableMap pendingCamera;
  private boolean initialRegionSet;
  private boolean initialCameraSet;

  public BaiduMapView(ThemedReactContext context) {
    super(context);
    this.context = context;
    mapView = new TextureMapView(context);
    map = mapView.getMap();
    addView(mapView, new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
    context.addLifecycleEventListener(this);
    bindListeners();
  }

  private void bindListeners() {
    map.setOnMapLoadedCallback(() -> {
      loaded = true;
      emit("onMapReady", Arguments.createMap());
      emit("onMapLoaded", Arguments.createMap());
      applyPendingCamera();
    });

    map.setOnMapClickListener(new BaiduMap.OnMapClickListener() {
      @Override
      public void onMapClick(LatLng latLng) {
        WritableMap event = coordinateEvent(latLng);
        event.putString("action", "press");
        emit("onPress", event);
      }

      @Override
      public void onMapPoiClick(MapPoi mapPoi) {
        WritableMap event = Arguments.createMap();
        event.putString("placeId", mapPoi.getUid());
        event.putString("name", mapPoi.getName());
        WritableMap coord = Arguments.createMap();
        coord.putDouble("latitude", mapPoi.getPosition().latitude);
        coord.putDouble("longitude", mapPoi.getPosition().longitude);
        event.putMap("coordinate", coord);
        emit("onPoiClick", event);
      }
    });

    map.setOnMapLongClickListener(latLng -> {
      WritableMap event = coordinateEvent(latLng);
      event.putString("action", "long-press");
      emit("onLongPress", event);
    });

    map.setOnMapStatusChangeListener(new BaiduMap.OnMapStatusChangeListener() {
      @Override
      public void onMapStatusChangeStart(MapStatus status) {
        emitRegion("onRegionChangeStart", status, false);
      }

      @Override
      public void onMapStatusChangeStart(MapStatus status, int reason) {
        emitRegion("onRegionChangeStart", status, reason == 1);
      }

      @Override
      public void onMapStatusChange(MapStatus status) {
        emitRegion("onRegionChange", status, true);
        if (handlePanDrag) {
          WritableMap event = coordinateEvent(status.target);
          emit("onPanDrag", event);
        }
      }

      @Override
      public void onMapStatusChangeFinish(MapStatus status) {
        emitRegion("onRegionChangeComplete", status, true);
      }
    });

    map.setOnMarkerClickListener(marker -> {
      BaiduMapMarker view = markerMap.get(marker);
      if (view != null) {
        WritableMap event = Arguments.createMap();
        event.putString("action", "marker-press");
        event.putString("id", view.getIdentifier());
        WritableMap coord = Arguments.createMap();
        coord.putDouble("latitude", marker.getPosition().latitude);
        coord.putDouble("longitude", marker.getPosition().longitude);
        event.putMap("coordinate", coord);
        emit("onMarkerPress", event);
        view.showCallout();
      }
      return true;
    });

    map.setOnMarkerDragListener(new BaiduMap.OnMarkerDragListener() {
      @Override
      public void onMarkerDrag(Marker marker) {
        emitMarkerDrag("onMarkerDrag", marker);
      }

      @Override
      public void onMarkerDragEnd(Marker marker) {
        emitMarkerDrag("onMarkerDragEnd", marker);
      }

      @Override
      public void onMarkerDragStart(Marker marker) {
        emitMarkerDrag("onMarkerDragStart", marker);
      }
    });
  }

  private void emitMarkerDrag(String name, Marker marker) {
    BaiduMapMarker view = markerMap.get(marker);
    WritableMap event = Arguments.createMap();
    if (view != null) {
      event.putString("id", view.getIdentifier());
    }
    WritableMap coord = Arguments.createMap();
    coord.putDouble("latitude", marker.getPosition().latitude);
    coord.putDouble("longitude", marker.getPosition().longitude);
    event.putMap("coordinate", coord);
    emit(name, event);
  }

  private WritableMap coordinateEvent(LatLng latLng) {
    WritableMap event = Arguments.createMap();
    WritableMap coord = Arguments.createMap();
    coord.putDouble("latitude", latLng.latitude);
    coord.putDouble("longitude", latLng.longitude);
    event.putMap("coordinate", coord);
    Point screen = map.getMapStatus() != null
      ? map.getProjection().toScreenLocation(latLng)
      : new Point(0, 0);
    WritableMap position = Arguments.createMap();
    position.putDouble("x", screen.x);
    position.putDouble("y", screen.y);
    event.putMap("position", position);
    return event;
  }

  private void emitRegion(String name, MapStatus status, boolean isGesture) {
    WritableMap region = Arguments.createMap();
    region.putDouble("latitude", status.target.latitude);
    region.putDouble("longitude", status.target.longitude);
    // Approx deltas from bound
    LatLngBounds bounds = status.bound;
    double latDelta = 0.02;
    double lngDelta = 0.02;
    if (bounds != null) {
      latDelta = Math.abs(bounds.northeast.latitude - bounds.southwest.latitude);
      lngDelta = Math.abs(bounds.northeast.longitude - bounds.southwest.longitude);
    }
    region.putDouble("latitudeDelta", latDelta);
    region.putDouble("longitudeDelta", lngDelta);

    WritableMap event = Arguments.createMap();
    // Fabric map emits region directly in some handlers; Paper uses nested region in onChange.
    // Match Google Android Paper: send region as event body fields too.
    event.putDouble("latitude", status.target.latitude);
    event.putDouble("longitude", status.target.longitude);
    event.putDouble("latitudeDelta", latDelta);
    event.putDouble("longitudeDelta", lngDelta);
    event.putBoolean("isGesture", isGesture);
    emit(name, event);
  }

  private void emit(String eventName, WritableMap event) {
    ReactContext reactContext = (ReactContext) getContext();
    if (reactContext == null || !reactContext.hasActiveReactInstance()) {
      return;
    }
    try {
      reactContext.getJSModule(RCTEventEmitter.class).receiveEvent(getId(), eventName, event);
    } catch (Throwable ignored) {
      // New Architecture / bridgeless: Paper event bridge may be unavailable.
    }
  }

  @Override
  protected void onAttachedToWindow() {
    super.onAttachedToWindow();
    // Ensure map tiles resume after RN remount.
    if (!destroyed) {
      mapView.onResume();
      if (!loaded) {
        // Soft ready signal for JS overlays when onMapLoaded is delayed.
        post(() -> {
          if (!loaded) {
            loaded = true;
            emit("onMapReady", Arguments.createMap());
            applyPendingCamera();
          }
        });
      }
    }
  }

  @Override
  public void addView(View child, int index) {
    if (child instanceof BaiduMapFeature) {
      BaiduMapFeature feature = (BaiduMapFeature) child;
      features.add(index, feature);
      feature.addToMap(map);
      if (feature instanceof BaiduMapMarker) {
        BaiduMapMarker marker = (BaiduMapMarker) feature;
        Marker m = marker.getMarker();
        if (m != null) {
          markerMap.put(m, marker);
        }
      }
      return;
    }
    super.addView(child, index);
  }

  @Override
  public void removeViewAt(int index) {
    // Prefer feature list when applicable
    if (index >= 0 && index < features.size() && getChildAt(index) == null) {
      BaiduMapFeature feature = features.remove(index);
      if (feature instanceof BaiduMapMarker) {
        Marker m = ((BaiduMapMarker) feature).getMarker();
        if (m != null) markerMap.remove(m);
      }
      feature.removeFromMap(map);
      return;
    }
    View child = getChildAt(index);
    if (child instanceof BaiduMapFeature) {
      BaiduMapFeature feature = (BaiduMapFeature) child;
      features.remove(feature);
      if (feature instanceof BaiduMapMarker) {
        Marker m = ((BaiduMapMarker) feature).getMarker();
        if (m != null) markerMap.remove(m);
      }
      feature.removeFromMap(map);
      return;
    }
    if (child != mapView) {
      super.removeViewAt(index);
    }
  }

  public void addFeature(BaiduMapFeature feature, int index) {
    int insertAt = Math.max(0, Math.min(index, features.size()));
    features.add(insertAt, feature);
    feature.addToMap(map);
    if (feature instanceof BaiduMapMarker) {
      Marker m = ((BaiduMapMarker) feature).getMarker();
      if (m != null) {
        markerMap.put(m, (BaiduMapMarker) feature);
      }
    }
  }

  public void removeFeatureAt(int index) {
    BaiduMapFeature feature = features.remove(index);
    if (feature instanceof BaiduMapMarker) {
      Marker m = ((BaiduMapMarker) feature).getMarker();
      if (m != null) markerMap.remove(m);
    }
    feature.removeFromMap(map);
  }

  public int getFeatureCount() {
    return features.size();
  }

  public BaiduMapFeature getFeatureAt(int index) {
    return features.get(index);
  }

  public BaiduMap getMap() {
    return map;
  }

  public void setRegion(ReadableMap region) {
    moveToRegion(region, false);
  }

  public void setInitialRegion(ReadableMap region) {
    pendingRegion = region;
    if (loaded && !initialRegionSet) {
      moveToRegion(region, false);
      initialRegionSet = true;
    }
  }

  public void setCamera(ReadableMap camera) {
    moveToCamera(camera, 0);
  }

  public void setInitialCamera(ReadableMap camera) {
    pendingCamera = camera;
    if (loaded && !initialCameraSet) {
      moveToCamera(camera, 0);
      initialCameraSet = true;
    }
  }

  private void applyPendingCamera() {
    if (pendingRegion != null && !initialRegionSet) {
      moveToRegion(pendingRegion, false);
      initialRegionSet = true;
    } else if (pendingCamera != null && !initialCameraSet) {
      moveToCamera(pendingCamera, 0);
      initialCameraSet = true;
    }
  }

  public void moveToRegion(ReadableMap region, boolean animated) {
    if (region == null) {
      return;
    }
    animateToRegion(region, animated ? 500 : 0);
  }

  public void moveToCamera(ReadableMap camera, int duration) {
    if (camera == null) return;
    MapStatus.Builder builder = new MapStatus.Builder(map.getMapStatus());
    if (camera.hasKey("center")) {
      ReadableMap center = camera.getMap("center");
      builder.target(new LatLng(center.getDouble("latitude"), center.getDouble("longitude")));
    }
    if (camera.hasKey("zoom")) {
      builder.zoom((float) camera.getDouble("zoom"));
    }
    if (camera.hasKey("heading")) {
      builder.rotate((float) camera.getDouble("heading"));
    }
    if (camera.hasKey("pitch")) {
      builder.overlook((float) -camera.getDouble("pitch"));
    }
    MapStatusUpdate update = MapStatusUpdateFactory.newMapStatus(builder.build());
    if (duration > 0) {
      map.animateMapStatus(update, duration);
    } else {
      map.setMapStatus(update);
    }
  }

  public void animateToRegion(ReadableMap region, int duration) {
    if (region == null) {
      return;
    }
    double lat = region.getDouble("latitude");
    double lng = region.getDouble("longitude");
    float zoom = 15f;
    if (map.getMapStatus() != null) {
      zoom = map.getMapStatus().zoom;
    }
    // Prefer latDelta → approximate zoom so “回到中心”效果稳定
    if (region.hasKey("latitudeDelta")) {
      double latDelta = Math.max(1e-6, region.getDouble("latitudeDelta"));
      zoom = (float) Math.max(3.0, Math.min(21.0, Math.log(360.0 / latDelta) / Math.log(2.0)));
    }
    MapStatusUpdate update =
        MapStatusUpdateFactory.newLatLngZoom(new LatLng(lat, lng), zoom);
    if (duration > 0) {
      map.animateMapStatus(update, duration);
    } else {
      map.setMapStatus(update);
    }
  }

  public void fitToCoordinates(ReadableArray coordinates, ReadableMap edgePadding, boolean animated) {
    if (coordinates == null || coordinates.size() == 0) return;
    LatLngBounds.Builder builder = new LatLngBounds.Builder();
    for (int i = 0; i < coordinates.size(); i++) {
      ReadableMap c = coordinates.getMap(i);
      builder.include(new LatLng(c.getDouble("latitude"), c.getDouble("longitude")));
    }
    int left = 0, top = 0, right = 0, bottom = 0;
    float density = getResources().getDisplayMetrics().density;
    if (edgePadding != null) {
      if (edgePadding.hasKey("left")) left = (int) (edgePadding.getDouble("left") * density);
      if (edgePadding.hasKey("top")) top = (int) (edgePadding.getDouble("top") * density);
      if (edgePadding.hasKey("right")) right = (int) (edgePadding.getDouble("right") * density);
      if (edgePadding.hasKey("bottom")) bottom = (int) (edgePadding.getDouble("bottom") * density);
    }
    MapStatusUpdate update = MapStatusUpdateFactory.newLatLngBounds(builder.build(), left, top, right, bottom);
    if (animated) map.animateMapStatus(update); else map.setMapStatus(update);
  }

  public void fitToElements(ReadableMap edgePadding, boolean animated) {
    LatLngBounds.Builder builder = new LatLngBounds.Builder();
    boolean has = false;
    for (BaiduMapFeature feature : features) {
      if (feature instanceof BaiduMapMarker) {
        Marker m = ((BaiduMapMarker) feature).getMarker();
        if (m != null) {
          builder.include(m.getPosition());
          has = true;
        }
      }
    }
    if (!has) return;
    MapStatusUpdate update = MapStatusUpdateFactory.newLatLngBounds(builder.build());
    if (animated) map.animateMapStatus(update); else map.setMapStatus(update);
  }

  public void fitToSuppliedMarkers(ReadableArray markers, ReadableMap edgePadding, boolean animated) {
    LatLngBounds.Builder builder = new LatLngBounds.Builder();
    boolean has = false;
    for (int i = 0; i < markers.size(); i++) {
      String id = markers.getString(i);
      for (BaiduMapFeature feature : features) {
        if (feature instanceof BaiduMapMarker) {
          BaiduMapMarker marker = (BaiduMapMarker) feature;
          if (id != null && id.equals(marker.getIdentifier()) && marker.getMarker() != null) {
            builder.include(marker.getMarker().getPosition());
            has = true;
          }
        }
      }
    }
    if (!has) return;
    MapStatusUpdate update = MapStatusUpdateFactory.newLatLngBounds(builder.build());
    if (animated) map.animateMapStatus(update); else map.setMapStatus(update);
  }

  public void setMapBoundaries(ReadableMap northEast, ReadableMap southWest) {
    LatLng ne = new LatLng(northEast.getDouble("latitude"), northEast.getDouble("longitude"));
    LatLng sw = new LatLng(southWest.getDouble("latitude"), southWest.getDouble("longitude"));
    LatLngBounds bounds = new LatLngBounds.Builder().include(ne).include(sw).build();
    map.setMapStatusLimits(bounds);
  }

  public void setMapType(String mapType) {
    if (mapType == null) return;
    switch (mapType) {
      case "satellite":
        map.setMapType(BaiduMap.MAP_TYPE_SATELLITE);
        break;
      case "none":
        map.setMapType(BaiduMap.MAP_TYPE_NONE);
        break;
      default:
        map.setMapType(BaiduMap.MAP_TYPE_NORMAL);
        break;
    }
  }

  public void setShowsUserLocation(boolean show) {
    showsUserLocation = show;
    map.setMyLocationEnabled(show);
  }

  public void setUserLocation(ReadableMap location) {
    if (!showsUserLocation || location == null) return;
    MyLocationData.Builder builder = new MyLocationData.Builder()
      .latitude(location.getDouble("latitude"))
      .longitude(location.getDouble("longitude"));
    if (location.hasKey("accuracy")) {
      builder.accuracy((float) location.getDouble("accuracy"));
    }
    if (location.hasKey("heading")) {
      builder.direction((float) location.getDouble("heading"));
    }
    map.setMyLocationData(builder.build());
    map.setMyLocationConfiguration(new MyLocationConfiguration(
      MyLocationConfiguration.LocationMode.NORMAL, true, null));
  }

  public void setShowsTraffic(boolean enabled) {
    map.setTrafficEnabled(enabled);
  }

  public void setShowsBuildings(boolean enabled) {
    // Baidu: indoor/buildings approximated via setBaiduHeatMap not available; no-op for buildings
  }

  public void setShowsIndoors(boolean enabled) {
    // no-op / limited Baidu indoor API
  }

  public void setZoomEnabled(boolean enabled) {
    map.getUiSettings().setZoomGesturesEnabled(enabled);
  }

  public void setScrollEnabled(boolean enabled) {
    map.getUiSettings().setScrollGesturesEnabled(enabled);
  }

  public void setRotateEnabled(boolean enabled) {
    map.getUiSettings().setRotateGesturesEnabled(enabled);
  }

  public void setPitchEnabled(boolean enabled) {
    map.getUiSettings().setOverlookingGesturesEnabled(enabled);
  }

  public void setToolbarEnabled(boolean enabled) {
    // Baidu has no Google-style toolbar; ignore
  }

  public void setShowsMyLocationButton(boolean enabled) {
    // Baidu location button depends on custom UI; ignore
  }

  public void setMinZoomLevel(float zoom) {
    map.setMaxAndMinZoomLevel(map.getMaxZoomLevel(), zoom);
  }

  public void setMaxZoomLevel(float zoom) {
    map.setMaxAndMinZoomLevel(zoom, map.getMinZoomLevel());
  }

  public void setMapPadding(ReadableMap padding) {
    if (padding == null) return;
    float density = getResources().getDisplayMetrics().density;
    int left = padding.hasKey("left") ? (int) (padding.getDouble("left") * density) : 0;
    int top = padding.hasKey("top") ? (int) (padding.getDouble("top") * density) : 0;
    int right = padding.hasKey("right") ? (int) (padding.getDouble("right") * density) : 0;
    int bottom = padding.hasKey("bottom") ? (int) (padding.getDouble("bottom") * density) : 0;
    map.setViewPadding(left, top, right, bottom);
  }

  public void setHandlePanDrag(boolean handlePanDrag) {
    this.handlePanDrag = handlePanDrag;
  }

  public void setCustomMapStyleString(@Nullable String style) {
    // Baidu custom style via MapView.setMapCustomStylePath / options — skip if null
  }

  public void setLiteMode(boolean liteMode) {
    // not applicable
  }

  public void doDestroy() {
    if (destroyed) return;
    destroyed = true;
    context.removeLifecycleEventListener(this);
    mapView.onDestroy();
  }

  @Override
  public void onHostResume() {
    if (!destroyed) {
      mapView.onResume();
      paused = false;
    }
  }

  @Override
  public void onHostPause() {
    if (!destroyed) {
      mapView.onPause();
      paused = true;
    }
  }

  @Override
  public void onHostDestroy() {
    doDestroy();
  }
}
