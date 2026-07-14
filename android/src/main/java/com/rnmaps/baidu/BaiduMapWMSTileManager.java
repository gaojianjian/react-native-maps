package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapWMSTileManager extends ViewGroupManager<BaiduMapWMSTile> {
  @NonNull @Override public String getName() { return "AIRBaiduMapWMSTile"; }
  @NonNull @Override protected BaiduMapWMSTile createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapWMSTile(c); }
  @ReactProp(name = "urlTemplate") public void setUrlTemplate(BaiduMapWMSTile v, String t) { v.setUrlTemplate(t); }
  @ReactProp(name = "maximumZ", defaultFloat = 21) public void setMaximumZ(BaiduMapWMSTile v, float z) { v.setMaximumZ(z); }
  @ReactProp(name = "minimumZ", defaultFloat = 0) public void setMinimumZ(BaiduMapWMSTile v, float z) { v.setMinimumZ(z); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapWMSTile v, float z) { v.setZIndex(z); }
}
