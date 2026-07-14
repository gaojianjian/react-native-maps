package com.rnmaps.baidu;

import android.graphics.Color;

import androidx.annotation.NonNull;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapPolylineManager extends ViewGroupManager<BaiduMapPolyline> {
  @NonNull @Override public String getName() { return "AIRBaiduMapPolyline"; }
  @NonNull @Override protected BaiduMapPolyline createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapPolyline(c); }
  @ReactProp(name = "coordinates") public void setCoordinates(BaiduMapPolyline v, ReadableArray a) { v.setCoordinates(a); }
  @ReactProp(name = "strokeColor", defaultInt = Color.BLACK, customType = "Color") public void setStrokeColor(BaiduMapPolyline v, int c) { v.setStrokeColor(c); }
  @ReactProp(name = "strokeWidth", defaultFloat = 1f) public void setStrokeWidth(BaiduMapPolyline v, float w) { v.setStrokeWidth(w); }
  @ReactProp(name = "geodesic", defaultBoolean = false) public void setGeodesic(BaiduMapPolyline v, boolean g) { v.setGeodesic(g); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapPolyline v, float z) { v.setZIndex((int) z); }
}
