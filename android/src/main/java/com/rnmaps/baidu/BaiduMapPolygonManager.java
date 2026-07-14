package com.rnmaps.baidu;

import android.graphics.Color;
import androidx.annotation.NonNull;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapPolygonManager extends ViewGroupManager<BaiduMapPolygon> {
  @NonNull @Override public String getName() { return "AIRBaiduMapPolygon"; }
  @NonNull @Override protected BaiduMapPolygon createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapPolygon(c); }
  @ReactProp(name = "coordinates") public void setCoordinates(BaiduMapPolygon v, ReadableArray a) { v.setCoordinates(a); }
  @ReactProp(name = "fillColor", customType = "Color") public void setFillColor(BaiduMapPolygon v, int c) { v.setFillColor(c); }
  @ReactProp(name = "strokeColor", defaultInt = Color.BLACK, customType = "Color") public void setStrokeColor(BaiduMapPolygon v, int c) { v.setStrokeColor(c); }
  @ReactProp(name = "strokeWidth", defaultFloat = 1f) public void setStrokeWidth(BaiduMapPolygon v, float w) { v.setStrokeWidth(w); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapPolygon v, float z) { v.setZIndex((int) z); }
}
