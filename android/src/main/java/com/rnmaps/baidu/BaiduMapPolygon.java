package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Color;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.Polygon;
import com.baidu.mapapi.map.PolygonOptions;
import com.baidu.mapapi.map.Stroke;
import com.baidu.mapapi.model.LatLng;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

import java.util.ArrayList;
import java.util.List;

public class BaiduMapPolygon extends BaiduMapFeature {
  private PolygonOptions options = new PolygonOptions();
  private Polygon polygon;
  private BaiduMap map;
  private List<LatLng> points = new ArrayList<>();
  private int fillColor = Color.TRANSPARENT;
  private int strokeColor = Color.BLACK;
  private float strokeWidth = 1f;
  private int zIndex;

  public BaiduMapPolygon(Context context) {
    super(context);
  }

  private int strokeWidthPx() {
    float density = getResources().getDisplayMetrics().density;
    return Math.max(1, Math.round(strokeWidth * density));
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

  public void setFillColor(int color) {
    fillColor = color;
    if (polygon != null) {
      polygon.setFillColor(color);
    }
  }

  public void setStrokeColor(int color) {
    strokeColor = color;
    if (polygon != null) {
      polygon.setStroke(new Stroke(strokeWidthPx(), color));
    }
  }

  public void setStrokeWidth(float width) {
    strokeWidth = width;
    if (polygon != null) {
      polygon.setStroke(new Stroke(strokeWidthPx(), strokeColor));
    }
  }

  public void setZIndex(int zIndex) {
    this.zIndex = zIndex;
    if (polygon != null) {
      polygon.setZIndex(zIndex);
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
    if (points.size() < 3) {
      return;
    }
    options =
        new PolygonOptions()
            .points(new ArrayList<>(points))
            .fillColor(fillColor)
            .stroke(new Stroke(strokeWidthPx(), strokeColor))
            .zIndex(zIndex);
    Overlay o = map.addOverlay(options);
    if (o instanceof Polygon) {
      polygon = (Polygon) o;
    }
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (polygon != null) {
      polygon.remove();
      polygon = null;
    }
  }

  @Override
  public Object getFeature() {
    return polygon;
  }
}
