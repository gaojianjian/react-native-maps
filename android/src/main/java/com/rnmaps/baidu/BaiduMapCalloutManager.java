package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapCalloutManager extends ViewGroupManager<BaiduMapCallout> {
  @NonNull @Override public String getName() { return "AIRBaiduMapCallout"; }
  @NonNull @Override protected BaiduMapCallout createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapCallout(c); }
  @ReactProp(name = "tooltip", defaultBoolean = false) public void setTooltip(BaiduMapCallout v, boolean t) { v.setTooltip(t); }
}
