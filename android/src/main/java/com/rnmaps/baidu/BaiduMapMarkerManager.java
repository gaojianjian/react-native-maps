package com.rnmaps.baidu;

import android.graphics.Color;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;

public class BaiduMapMarkerManager extends ViewGroupManager<BaiduMapMarker> {
  @NonNull
  @Override
  public String getName() {
    return "AIRBaiduMapMarker";
  }

  @NonNull
  @Override
  protected BaiduMapMarker createViewInstance(@NonNull ThemedReactContext context) {
    return new BaiduMapMarker(context);
  }

  @Override
  public void addView(BaiduMapMarker parent, View child, int index) {
    parent.addView(child, index);
  }

  @ReactProp(name = "coordinate")
  public void setCoordinate(BaiduMapMarker view, ReadableMap map) {
    view.setCoordinate(map);
  }

  @ReactProp(name = "title")
  public void setTitle(BaiduMapMarker view, String title) {
    view.setTitle(title);
  }

  @ReactProp(name = "identifier")
  public void setIdentifier(BaiduMapMarker view, String identifier) {
    view.setIdentifier(identifier);
  }

  @ReactProp(name = "description")
  public void setDescription(BaiduMapMarker view, String description) {
    view.setDescription(description);
  }

  @ReactProp(name = "anchor")
  public void setAnchor(BaiduMapMarker view, ReadableMap map) {
    if (map != null) view.setAnchor(map.getDouble("x"), map.getDouble("y"));
  }

  @ReactProp(name = "image")
  public void setImage(BaiduMapMarker view, @Nullable String uri) {
    view.setImage(uri);
  }

  @ReactProp(name = "pinColor", defaultInt = Color.RED, customType = "Color")
  public void setPinColor(BaiduMapMarker view, int color) {
    view.setPinColor(color);
  }

  @ReactProp(name = "rotation", defaultFloat = 0f)
  public void setRotation(BaiduMapMarker view, float rotation) {
    view.setRotation(rotation);
  }

  @ReactProp(name = "flat", defaultBoolean = false)
  public void setFlat(BaiduMapMarker view, boolean flat) {
    view.setFlat(flat);
  }

  @ReactProp(name = "draggable", defaultBoolean = false)
  public void setDraggable(BaiduMapMarker view, boolean draggable) {
    view.setDraggable(draggable);
  }

  @ReactProp(name = "zIndex", defaultFloat = 0f)
  public void setZIndex(BaiduMapMarker view, float zIndex) {
    view.setZIndex(zIndex);
  }

  @ReactProp(name = "opacity", defaultFloat = 1f)
  public void setOpacity(BaiduMapMarker view, float opacity) {
    view.setOpacity(opacity);
  }
}
