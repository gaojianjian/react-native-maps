package com.rnmaps.baidu;

import com.baidu.mapapi.map.BaiduMap;
import com.facebook.react.views.view.ReactViewGroup;
import android.content.Context;

public abstract class BaiduMapFeature extends ReactViewGroup {
  public BaiduMapFeature(Context context) {
    super(context);
  }

  public abstract void addToMap(BaiduMap map);

  public abstract void removeFromMap(BaiduMap map);

  public abstract Object getFeature();
}
