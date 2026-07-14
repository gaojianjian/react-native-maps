package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapOverlayManager extends ViewGroupManager<BaiduMapOverlay> {
  @NonNull @Override public String getName() { return "AIRBaiduMapOverlay"; }
  @NonNull @Override protected BaiduMapOverlay createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapOverlay(c); }
  @ReactProp(name = "bounds") public void setBounds(BaiduMapOverlay v, ReadableArray a) { v.setBounds(a); }
  @ReactProp(name = "image") public void setImage(BaiduMapOverlay v, @Nullable String uri) { v.setImage(uri); }
  @ReactProp(name = "opacity", defaultFloat = 1f) public void setOpacity(BaiduMapOverlay v, float o) { v.setOpacity(o); }
  @ReactProp(name = "bearing", defaultFloat = 0f) public void setBearing(BaiduMapOverlay v, float b) { v.setBearing(b); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapOverlay v, float z) { v.setZIndex((int) z); }
}
