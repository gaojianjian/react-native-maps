package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapHeatmapManager extends ViewGroupManager<BaiduMapHeatmap> {
  @NonNull @Override public String getName() { return "AIRBaiduMapHeatmap"; }
  @NonNull @Override protected BaiduMapHeatmap createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapHeatmap(c); }
  @ReactProp(name = "points") public void setPoints(BaiduMapHeatmap v, ReadableArray a) { v.setPoints(a); }
  @ReactProp(name = "radius", defaultInt = 20) public void setRadius(BaiduMapHeatmap v, int r) { v.setRadius(r); }
  @ReactProp(name = "opacity", defaultDouble = 0.7) public void setOpacity(BaiduMapHeatmap v, double o) { v.setOpacity(o); }
}
