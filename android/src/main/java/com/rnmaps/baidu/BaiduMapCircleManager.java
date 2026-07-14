package com.rnmaps.baidu;

import android.graphics.Color;
import androidx.annotation.NonNull;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapCircleManager extends ViewGroupManager<BaiduMapCircle> {
  @NonNull @Override public String getName() { return "AIRBaiduMapCircle"; }
  @NonNull @Override protected BaiduMapCircle createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapCircle(c); }
  @ReactProp(name = "center") public void setCenter(BaiduMapCircle v, ReadableMap m) { v.setCenter(m); }
  @ReactProp(name = "radius") public void setRadius(BaiduMapCircle v, double r) { v.setRadius(r); }
  @ReactProp(name = "fillColor", customType = "Color") public void setFillColor(BaiduMapCircle v, int c) { v.setFillColor(c); }
  @ReactProp(name = "strokeColor", defaultInt = Color.BLACK, customType = "Color") public void setStrokeColor(BaiduMapCircle v, int c) { v.setStrokeColor(c); }
  @ReactProp(name = "strokeWidth", defaultFloat = 1f) public void setStrokeWidth(BaiduMapCircle v, float w) { v.setStrokeWidth(w); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapCircle v, float z) { v.setZIndex((int) z); }
}
