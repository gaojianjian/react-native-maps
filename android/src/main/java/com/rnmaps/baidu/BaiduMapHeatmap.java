package com.rnmaps.baidu;

import android.content.Context;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.HeatMap;
import com.baidu.mapapi.map.WeightedLatLng;
import com.baidu.mapapi.model.LatLng;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

import java.util.ArrayList;
import java.util.List;

public class BaiduMapHeatmap extends BaiduMapFeature {
  private HeatMap heatMap;
  private final List<WeightedLatLng> points = new ArrayList<>();
  private float radius = 20;
  private float opacity = 0.7f;

  public BaiduMapHeatmap(Context context) {
    super(context);
  }

  public void setPoints(ReadableArray arr) {
    points.clear();
    if (arr == null) {
      return;
    }
    for (int i = 0; i < arr.size(); i++) {
      ReadableMap p = arr.getMap(i);
      double weight = p.hasKey("weight") ? p.getDouble("weight") : 1.0;
      points.add(
          new WeightedLatLng(
              new LatLng(p.getDouble("latitude"), p.getDouble("longitude")), weight));
    }
  }

  public void setRadius(int radius) {
    this.radius = radius;
  }

  public void setOpacity(double opacity) {
    this.opacity = (float) opacity;
  }

  @Override
  public void addToMap(BaiduMap map) {
    if (points.isEmpty()) {
      return;
    }
    heatMap =
        new HeatMap.Builder()
            .weightedData(points)
            .radius((int) radius)
            .opacity(opacity)
            .build();
    map.addHeatMap(heatMap);
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (heatMap != null) {
      heatMap.removeHeatMap();
      heatMap = null;
    }
  }

  @Override
  public Object getFeature() {
    return heatMap;
  }
}
