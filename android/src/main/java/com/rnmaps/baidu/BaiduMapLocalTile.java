package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.FileTileProvider;
import com.baidu.mapapi.map.Tile;
import com.baidu.mapapi.map.TileOverlay;
import com.baidu.mapapi.map.TileOverlayOptions;

import java.io.ByteArrayOutputStream;
import java.io.File;

public class BaiduMapLocalTile extends BaiduMapFeature {
  private TileOverlay overlay;
  private String pathTemplate;
  private float tileSize = 256;
  private float zIndex;

  public BaiduMapLocalTile(Context context) {
    super(context);
  }

  public void setPathTemplate(String path) {
    pathTemplate = path;
  }

  public void setTileSize(float size) {
    tileSize = size;
  }

  public void setZIndex(float z) {
    zIndex = z;
  }

  @Override
  public void addToMap(BaiduMap map) {
    if (pathTemplate == null) {
      return;
    }
    FileTileProvider provider = new FileTileProvider() {
      @Override
      public Tile getTile(int x, int y, int zoom) {
        String path = pathTemplate
            .replace("{x}", String.valueOf(x))
            .replace("{y}", String.valueOf(y))
            .replace("{z}", String.valueOf(zoom));
        File file = new File(path);
        if (!file.exists()) {
          return null;
        }
        Bitmap bitmap = BitmapFactory.decodeFile(path);
        if (bitmap == null) {
          return null;
        }
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, bos);
        return new Tile((int) tileSize, (int) tileSize, bos.toByteArray());
      }

      @Override
      public int getMaxDisLevel() {
        return 21;
      }

      @Override
      public int getMinDisLevel() {
        return 0;
      }
    };
    TileOverlayOptions options = new TileOverlayOptions().tileProvider(provider);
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
