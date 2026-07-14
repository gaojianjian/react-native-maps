package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Color;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Circle;
import com.baidu.mapapi.map.CircleOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.Stroke;
import com.baidu.mapapi.model.LatLng;
import com.facebook.react.bridge.ReadableMap;

public class BaiduMapCircle extends BaiduMapFeature {
  private CircleOptions options = new CircleOptions();
  private Circle circle;
  private BaiduMap map;
  private LatLng center = new LatLng(0, 0);
  private double radius;
  private int fillColor = Color.TRANSPARENT;
  private int strokeColor = Color.BLACK;
  private float strokeWidth = 1f;
  private int zIndex;
  private boolean hasCenter;

  public BaiduMapCircle(Context context) {
    super(context);
  }

  private int strokeWidthPx() {
    float density = getResources().getDisplayMetrics().density;
    return Math.max(1, Math.round(strokeWidth * density));
  }

  public void setCenter(ReadableMap centerMap) {
    if (centerMap == null) {
      return;
    }
    center = new LatLng(centerMap.getDouble("latitude"), centerMap.getDouble("longitude"));
    hasCenter = true;
    refreshOverlay();
  }

  public void setRadius(double radius) {
    this.radius = radius;
    if (circle != null) {
      circle.setRadius((int) Math.max(1, Math.round(radius)));
    } else {
      refreshOverlay();
    }
  }

  public void setFillColor(int color) {
    fillColor = color;
    if (circle != null) {
      circle.setFillColor(color);
    }
  }

  public void setStrokeColor(int color) {
    strokeColor = color;
    if (circle != null) {
      circle.setStroke(new Stroke(strokeWidthPx(), color));
    }
  }

  public void setStrokeWidth(float width) {
    strokeWidth = width;
    if (circle != null) {
      circle.setStroke(new Stroke(strokeWidthPx(), strokeColor));
    }
  }

  public void setZIndex(int zIndex) {
    this.zIndex = zIndex;
    if (circle != null) {
      circle.setZIndex(zIndex);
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
    if (!hasCenter || radius <= 0) {
      return;
    }
    options =
        new CircleOptions()
            .center(center)
            .radius((int) Math.max(1, Math.round(radius)))
            .fillColor(fillColor)
            .stroke(new Stroke(strokeWidthPx(), strokeColor))
            .zIndex(zIndex);
    Overlay o = map.addOverlay(options);
    if (o instanceof Circle) {
      circle = (Circle) o;
    }
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (circle != null) {
      circle.remove();
      circle = null;
    }
  }

  @Override
  public Object getFeature() {
    return circle;
  }
}
