package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapLocalTileManager extends ViewGroupManager<BaiduMapLocalTile> {
  @NonNull @Override public String getName() { return "AIRBaiduMapLocalTile"; }
  @NonNull @Override protected BaiduMapLocalTile createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapLocalTile(c); }
  @ReactProp(name = "pathTemplate") public void setPathTemplate(BaiduMapLocalTile v, String p) { v.setPathTemplate(p); }
  @ReactProp(name = "tileSize", defaultFloat = 256) public void setTileSize(BaiduMapLocalTile v, float s) { v.setTileSize(s); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapLocalTile v, float z) { v.setZIndex(z); }
}
