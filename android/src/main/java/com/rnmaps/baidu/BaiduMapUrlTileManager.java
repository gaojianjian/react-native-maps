package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapUrlTileManager extends ViewGroupManager<BaiduMapUrlTile> {
  @NonNull @Override public String getName() { return "AIRBaiduMapUrlTile"; }
  @NonNull @Override protected BaiduMapUrlTile createViewInstance(@NonNull ThemedReactContext c) { return new BaiduMapUrlTile(c); }
  @ReactProp(name = "urlTemplate") public void setUrlTemplate(BaiduMapUrlTile v, String t) { v.setUrlTemplate(t); }
  @ReactProp(name = "maximumZ", defaultFloat = 21) public void setMaximumZ(BaiduMapUrlTile v, float z) { v.setMaximumZ(z); }
  @ReactProp(name = "minimumZ", defaultFloat = 0) public void setMinimumZ(BaiduMapUrlTile v, float z) { v.setMinimumZ(z); }
  @ReactProp(name = "zIndex", defaultFloat = 0) public void setZIndex(BaiduMapUrlTile v, float z) { v.setZIndex(z); }
  @ReactProp(name = "shouldReplaceMapContent", defaultBoolean = true) public void setShouldReplaceMapContent(BaiduMapUrlTile v, boolean b) { v.setShouldReplaceMapContent(b); }
}
