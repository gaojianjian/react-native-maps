package com.rnmaps.baidu;

import androidx.annotation.NonNull;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.views.view.ReactViewGroup;

/** Android does not support CalloutSubview; registered for name completeness. */
public class BaiduMapCalloutSubviewManager extends ViewGroupManager<ReactViewGroup> {
  @NonNull @Override public String getName() { return "AIRBaiduMapCalloutSubview"; }
  @NonNull @Override protected ReactViewGroup createViewInstance(@NonNull ThemedReactContext c) { return new ReactViewGroup(c); }
}
