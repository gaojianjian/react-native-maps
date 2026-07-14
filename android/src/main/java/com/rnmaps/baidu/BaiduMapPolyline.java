package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Color;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.LatLng;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

import java.util.ArrayList;
import java.util.List;

public class BaiduMapPolyline extends BaiduMapFeature {
  private PolylineOptions options = new PolylineOptions();
  private Polyline polyline;
  private BaiduMap map;
  private List<LatLng> points = new ArrayList<>();
  private int color = Color.BLACK;
  private float width = 1f;
  private boolean geodesic;
  private int zIndex;

  public BaiduMapPolyline(Context context) {
    super(context);
  }

  private int strokeWidthPx() {
    float density = getResources().getDisplayMetrics().density;
    return Math.max(1, Math.round(width * density));
  }

  public void setCoordinates(ReadableArray coordinates) {
    points.clear();
    if (coordinates != null) {
      for (int i = 0; i < coordinates.size(); i++) {
        ReadableMap c = coordinates.getMap(i);
        if (c == null) {
          continue;
        }
        points.add(new LatLng(c.getDouble("latitude"), c.getDouble("longitude")));
      }
    }
    refreshOverlay();
  }

  public void setStrokeColor(int color) {
    this.color = color;
    if (polyline != null) {
      polyline.setColor(color);
    }
  }

  public void setStrokeWidth(float width) {
    this.width = width;
    if (polyline != null) {
      polyline.setWidth(strokeWidthPx());
    }
  }

  public void setGeodesic(boolean geodesic) {
    this.geodesic = geodesic;
  }

  public void setZIndex(int zIndex) {
    this.zIndex = zIndex;
    if (polyline != null) {
      polyline.setZIndex(zIndex);
    }
  }

  private void refreshOverlay() {
    if (map == null) {
      return;
    }
    removeFromMap(map);
    addToMap(map);
  }

  @Override
  public void addToMap(BaiduMap map) {
    this.map = map;
    if (points.size() < 2) {
      return;
    }
    options =
        new PolylineOptions()
            .points(new ArrayList<>(points))
            .color(color)
            .width(strokeWidthPx())
            .zIndex(zIndex);
    Overlay overlay = map.addOverlay(options);
    if (overlay instanceof Polyline) {
      polyline = (Polyline) overlay;
    }
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (polyline != null) {
      polyline.remove();
      polyline = null;
    }
  }

  @Override
  public Object getFeature() {
    return polyline;
  }
}
