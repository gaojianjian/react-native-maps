package com.rnmaps.baidu;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

import java.util.Map;

public class BaiduMapManager extends ViewGroupManager<BaiduMapView> {
  public static final String REACT_CLASS = "AIRBaiduMap";
  private final ReactApplicationContext appContext;

  public BaiduMapManager(ReactApplicationContext context) {
    this.appContext = context;
  }

  @NonNull
  @Override
  public String getName() {
    return REACT_CLASS;
  }

  @NonNull
  @Override
  protected BaiduMapView createViewInstance(@NonNull ThemedReactContext context) {
    return new BaiduMapView(context);
  }

  @Override
  public void onDropViewInstance(@NonNull BaiduMapView view) {
    view.doDestroy();
    super.onDropViewInstance(view);
  }

  @Override
  public void addView(BaiduMapView parent, View child, int index) {
    if (child instanceof BaiduMapFeature) {
      parent.addFeature((BaiduMapFeature) child, index);
    } else {
      parent.addView(child, index);
    }
  }

  @Override
  public int getChildCount(BaiduMapView parent) {
    return parent.getFeatureCount();
  }

  @Override
  public View getChildAt(BaiduMapView parent, int index) {
    return parent.getFeatureAt(index);
  }

  @Override
  public void removeViewAt(BaiduMapView parent, int index) {
    parent.removeFeatureAt(index);
  }

  @ReactProp(name = "region")
  public void setRegion(BaiduMapView view, ReadableMap region) {
    view.setRegion(region);
  }

  @ReactProp(name = "initialRegion")
  public void setInitialRegion(BaiduMapView view, ReadableMap region) {
    view.setInitialRegion(region);
  }

  @ReactProp(name = "camera")
  public void setCamera(BaiduMapView view, ReadableMap camera) {
    view.setCamera(camera);
  }

  @ReactProp(name = "initialCamera")
  public void setInitialCamera(BaiduMapView view, ReadableMap camera) {
    view.setInitialCamera(camera);
  }

  @ReactProp(name = "mapType")
  public void setMapType(BaiduMapView view, @Nullable String mapType) {
    view.setMapType(mapType);
  }

  @ReactProp(name = "customMapStyleString")
  public void setCustomMapStyleString(BaiduMapView view, @Nullable String style) {
    view.setCustomMapStyleString(style);
  }

  @ReactProp(name = "mapPadding")
  public void setMapPadding(BaiduMapView view, @Nullable ReadableMap padding) {
    view.setMapPadding(padding);
  }

  @ReactProp(name = "showsUserLocation", defaultBoolean = false)
  public void setShowsUserLocation(BaiduMapView view, boolean show) {
    view.setShowsUserLocation(show);
  }

  @ReactProp(name = "userLocation")
  public void setUserLocation(BaiduMapView view, ReadableMap location) {
    view.setUserLocation(location);
  }

  @ReactProp(name = "showsMyLocationButton", defaultBoolean = true)
  public void setShowsMyLocationButton(BaiduMapView view, boolean enabled) {
    view.setShowsMyLocationButton(enabled);
  }

  @ReactProp(name = "toolbarEnabled", defaultBoolean = true)
  public void setToolbarEnabled(BaiduMapView view, boolean enabled) {
    view.setToolbarEnabled(enabled);
  }

  @ReactProp(name = "handlePanDrag", defaultBoolean = false)
  public void setHandlePanDrag(BaiduMapView view, boolean handlePanDrag) {
    view.setHandlePanDrag(handlePanDrag);
  }

  @ReactProp(name = "showsTraffic", defaultBoolean = false)
  public void setShowsTraffic(BaiduMapView view, boolean enabled) {
    view.setShowsTraffic(enabled);
  }

  @ReactProp(name = "showsBuildings", defaultBoolean = true)
  public void setShowsBuildings(BaiduMapView view, boolean enabled) {
    view.setShowsBuildings(enabled);
  }

  @ReactProp(name = "showsIndoors", defaultBoolean = true)
  public void setShowsIndoors(BaiduMapView view, boolean enabled) {
    view.setShowsIndoors(enabled);
  }

  @ReactProp(name = "zoomEnabled", defaultBoolean = true)
  public void setZoomEnabled(BaiduMapView view, boolean enabled) {
    view.setZoomEnabled(enabled);
  }

  @ReactProp(name = "scrollEnabled", defaultBoolean = true)
  public void setScrollEnabled(BaiduMapView view, boolean enabled) {
    view.setScrollEnabled(enabled);
  }

  @ReactProp(name = "rotateEnabled", defaultBoolean = true)
  public void setRotateEnabled(BaiduMapView view, boolean enabled) {
    view.setRotateEnabled(enabled);
  }

  @ReactProp(name = "pitchEnabled", defaultBoolean = true)
  public void setPitchEnabled(BaiduMapView view, boolean enabled) {
    view.setPitchEnabled(enabled);
  }

  @ReactProp(name = "minZoomLevel")
  public void setMinZoomLevel(BaiduMapView view, float zoom) {
    view.setMinZoomLevel(zoom);
  }

  @ReactProp(name = "maxZoomLevel")
  public void setMaxZoomLevel(BaiduMapView view, float zoom) {
    view.setMaxZoomLevel(zoom);
  }

  @ReactProp(name = "liteMode", defaultBoolean = false)
  public void setLiteMode(BaiduMapView view, boolean liteMode) {
    view.setLiteMode(liteMode);
  }

  private static int readCommandInt(ReadableArray args, int index, int fallback) {
    if (args == null || args.size() <= index || args.isNull(index)) {
      return fallback;
    }
    try {
      return (int) args.getDouble(index);
    } catch (Throwable t) {
      try {
        return args.getInt(index);
      } catch (Throwable ignored) {
        return fallback;
      }
    }
  }

  private static boolean readCommandBoolean(ReadableArray args, int index, boolean fallback) {
    if (args == null || args.size() <= index || args.isNull(index)) {
      return fallback;
    }
    try {
      return args.getBoolean(index);
    } catch (Throwable ignored) {
      return fallback;
    }
  }

  @Override
  public void receiveCommand(@NonNull BaiduMapView view, String commandId, @Nullable ReadableArray args) {
    if (args == null) {
      args = Arguments.createArray();
    }
    switch (commandId) {
      case "1":
      case "setCamera":
        if (args.size() > 0) {
          view.moveToCamera(args.getMap(0), 0);
        }
        break;
      case "2":
      case "animateCamera":
        if (args.size() > 0) {
          view.moveToCamera(args.getMap(0), readCommandInt(args, 1, 500));
        }
        break;
      case "3":
      case "animateToRegion":
        if (args.size() > 0) {
          view.animateToRegion(args.getMap(0), readCommandInt(args, 1, 500));
        }
        break;
      case "4":
      case "fitToElements":
        if (args.size() > 0) {
          view.fitToElements(args.getMap(0), readCommandBoolean(args, 1, true));
        }
        break;
      case "5":
      case "fitToSuppliedMarkers":
        if (args.size() > 2) {
          view.fitToSuppliedMarkers(
              args.getArray(0), args.getMap(1), readCommandBoolean(args, 2, true));
        }
        break;
      case "6":
      case "fitToCoordinates":
        if (args.size() > 2) {
          view.fitToCoordinates(
              args.getArray(0), args.getMap(1), readCommandBoolean(args, 2, true));
        }
        break;
      case "7":
      case "setMapBoundaries":
        if (args.size() > 1) {
          view.setMapBoundaries(args.getMap(0), args.getMap(1));
        }
        break;
      case "8":
      case "setIndoorActiveLevelIndex":
        break;
      default:
        break;
    }
  }

  @Override
  public void receiveCommand(@NonNull BaiduMapView view, int commandId, @Nullable ReadableArray args) {
    receiveCommand(view, String.valueOf(commandId), args);
  }

  @Nullable
  @Override
  public Map<String, Integer> getCommandsMap() {
    return MapBuilder.<String, Integer>builder()
      .put("setCamera", 1)
      .put("animateCamera", 2)
      .put("animateToRegion", 3)
      .put("fitToElements", 4)
      .put("fitToSuppliedMarkers", 5)
      .put("fitToCoordinates", 6)
      .put("setMapBoundaries", 7)
      .put("setIndoorActiveLevelIndex", 8)
      .build();
  }

  @Nullable
  @Override
  public Map getExportedCustomDirectEventTypeConstants() {
    Map map = MapBuilder.of(
      "onMapReady", MapBuilder.of("registrationName", "onMapReady"),
      "onPress", MapBuilder.of("registrationName", "onPress"),
      "onLongPress", MapBuilder.of("registrationName", "onLongPress"),
      "onMarkerPress", MapBuilder.of("registrationName", "onMarkerPress"),
      "onCalloutPress", MapBuilder.of("registrationName", "onCalloutPress")
    );
    map.putAll(MapBuilder.of(
      "onUserLocationChange", MapBuilder.of("registrationName", "onUserLocationChange"),
      "onMarkerDragStart", MapBuilder.of("registrationName", "onMarkerDragStart"),
      "onMarkerDrag", MapBuilder.of("registrationName", "onMarkerDrag"),
      "onMarkerDragEnd", MapBuilder.of("registrationName", "onMarkerDragEnd"),
      "onPanDrag", MapBuilder.of("registrationName", "onPanDrag"),
      "onPoiClick", MapBuilder.of("registrationName", "onPoiClick")
    ));
    map.putAll(MapBuilder.of(
      "onMapLoaded", MapBuilder.of("registrationName", "onMapLoaded"),
      "onRegionChange", MapBuilder.of("registrationName", "onRegionChange"),
      "onRegionChangeStart", MapBuilder.of("registrationName", "onRegionChangeStart"),
      "onRegionChangeComplete", MapBuilder.of("registrationName", "onRegionChangeComplete"),
      "onDoublePress", MapBuilder.of("registrationName", "onDoublePress")
    ));
    return map;
  }
}
