package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.GroundOverlay;
import com.baidu.mapapi.map.GroundOverlayOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class BaiduMapOverlay extends BaiduMapFeature {
  private GroundOverlay overlay;
  private LatLngBounds bounds;
  private BitmapDescriptor image;
  private float transparency;
  private int zIndex;
  private float bearing;

  public BaiduMapOverlay(Context context) { super(context); }

  public void setBounds(ReadableArray boundsArr) {
    if (boundsArr == null || boundsArr.size() < 2) return;
    ReadableMap sw = boundsArr.getMap(0);
    ReadableMap ne = boundsArr.getMap(1);
    LatLng southwest = new LatLng(sw.getDouble("latitude"), sw.getDouble("longitude"));
    LatLng northeast = new LatLng(ne.getDouble("latitude"), ne.getDouble("longitude"));
    bounds = new LatLngBounds.Builder().include(southwest).include(northeast).build();
    if (overlay != null) overlay.setPositionFromBounds(bounds);
  }

  public void setImage(String uri) {
    if (uri == null) return;
    try {
      if (uri.startsWith("http")) {
        // sync load for simplicity; prefer async in production
        HttpURLConnection conn = (HttpURLConnection) new URL(uri).openConnection();
        conn.connect();
        InputStream is = conn.getInputStream();
        Bitmap bitmap = BitmapFactory.decodeStream(is);
        is.close();
        image = BitmapDescriptorFactory.fromBitmap(bitmap);
      } else {
        image = BitmapDescriptorFactory.fromPath(uri);
      }
      if (overlay != null && image != null) overlay.setImage(image);
    } catch (Exception ignored) {}
  }

  public void setOpacity(float opacity) {
    transparency = 1f - opacity;
    if (overlay != null) overlay.setTransparency(transparency);
  }

  public void setBearing(float bearing) {
    this.bearing = bearing;
  }

  public void setZIndex(int zIndex) {
    this.zIndex = zIndex;
    if (overlay != null) overlay.setZIndex(zIndex);
  }

  @Override public void addToMap(BaiduMap map) {
    if (bounds == null || image == null) return;
    GroundOverlayOptions options = new GroundOverlayOptions()
      .positionFromBounds(bounds)
      .image(image)
      .transparency(transparency)
      .zIndex(zIndex);
    Overlay o = map.addOverlay(options);
    if (o instanceof GroundOverlay) overlay = (GroundOverlay) o;
  }
  @Override public void removeFromMap(BaiduMap map) { if (overlay != null) { overlay.remove(); overlay = null; } }
  @Override public Object getFeature() { return overlay; }
}
