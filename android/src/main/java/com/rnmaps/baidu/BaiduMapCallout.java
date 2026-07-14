package com.rnmaps.baidu;

import android.content.Context;
import com.facebook.react.views.view.ReactViewGroup;

public class BaiduMapCallout extends ReactViewGroup {
  private boolean tooltip;
  public BaiduMapCallout(Context context) { super(context); }
  public void setTooltip(boolean tooltip) { this.tooltip = tooltip; }
  public boolean getTooltip() { return tooltip; }
}
