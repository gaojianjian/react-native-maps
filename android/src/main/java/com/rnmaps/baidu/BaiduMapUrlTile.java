package com.rnmaps.baidu;

import android.content.Context;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.TileOverlay;
import com.baidu.mapapi.map.TileOverlayOptions;

/**
 * Online tile layer via Baidu {@link TileOverlayOptions#urlString}.
 * Template should use Baidu placeholders (typically {x}/{y}/{z}).
 */
public class BaiduMapUrlTile extends BaiduMapFeature {
  private TileOverlay overlay;
  private String urlTemplate;
  private int maximumZ = 21;
  private int minimumZ = 0;
  private float zIndex;
  private boolean shouldReplaceMapContent = true;

  public BaiduMapUrlTile(Context context) {
    super(context);
  }

  public void setUrlTemplate(String urlTemplate) {
    this.urlTemplate = urlTemplate;
  }

  public void setMaximumZ(float z) {
    maximumZ = (int) z;
  }

  public void setMinimumZ(float z) {
    minimumZ = (int) z;
  }

  public void setZIndex(float z) {
    zIndex = z;
  }

  public void setShouldReplaceMapContent(boolean v) {
    shouldReplaceMapContent = v;
  }

  @Override
  public void addToMap(BaiduMap map) {
    if (urlTemplate == null) {
      return;
    }
    TileOverlayOptions options = new TileOverlayOptions();
    // 1 = online url tiles in Baidu SDK convention
    options.datasource = 1;
    options.urlString = urlTemplate;
    overlay = map.addTileLayer(options);
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (overlay != null) {
      overlay.removeTileOverlay();
      overlay = null;
    }
  }

  @Override
  public Object getFeature() {
    return overlay;
  }
}
