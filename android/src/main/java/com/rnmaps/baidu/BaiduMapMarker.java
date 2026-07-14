package com.rnmaps.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

import androidx.annotation.Nullable;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.facebook.react.bridge.ReadableMap;

public class BaiduMapMarker extends BaiduMapFeature {
  private MarkerOptions options = new MarkerOptions();
  private Marker marker;
  private BaiduMap map;
  private LatLng position = new LatLng(0, 0);
  private String identifier = "";
  private String title;
  private String snippet;
  private boolean draggable;
  private float rotation;
  private boolean flat;
  private float zIndex;
  private float opacity = 1f;
  private float anchorX = 0.5f;
  private float anchorY = 1f;
  private BitmapDescriptor icon;
  private BaiduMapCallout calloutView;
  private View customView;
  private int pinColor = 0xFFE74C3C;

  public BaiduMapMarker(Context context) {
    super(context);
  }

  public String getIdentifier() {
    return identifier;
  }

  public Marker getMarker() {
    return marker;
  }

  public void setIdentifier(String identifier) {
    this.identifier = identifier != null ? identifier : "";
  }

  public void setCoordinate(ReadableMap coordinate) {
    if (coordinate == null) {
      return;
    }
    position = new LatLng(coordinate.getDouble("latitude"), coordinate.getDouble("longitude"));
    if (marker != null) {
      marker.setPosition(position);
    }
  }

  public void setTitle(String title) {
    this.title = title;
    if (marker != null) {
      marker.setTitle(title);
    }
  }

  public void setDescription(String description) {
    this.snippet = description;
  }

  public void setAnchor(double x, double y) {
    anchorX = (float) x;
    anchorY = (float) y;
    if (marker != null) {
      marker.setAnchor(anchorX, anchorY);
    }
  }

  public void setImage(@Nullable String uri) {
    // keep default pin when no custom image
  }

  public void setIconBitmap(Bitmap bitmap) {
    if (bitmap != null) {
      icon = BitmapDescriptorFactory.fromBitmap(bitmap);
      if (marker != null) {
        marker.setIcon(icon);
      }
    }
  }

  public void setPinColor(int color) {
    pinColor = color | 0xFF000000;
    icon = null;
    if (marker != null) {
      marker.setIcon(buildDefaultIcon());
    }
  }

  public void setRotation(float rotation) {
    this.rotation = rotation;
    if (marker != null) {
      marker.setRotate(rotation);
    }
  }

  public void setFlat(boolean flat) {
    this.flat = flat;
    if (marker != null) {
      marker.setFlat(flat);
    }
  }

  public void setDraggable(boolean draggable) {
    this.draggable = draggable;
    if (marker != null) {
      marker.setDraggable(draggable);
    }
  }

  public void setZIndex(float zIndex) {
    this.zIndex = zIndex;
    if (marker != null) {
      marker.setZIndex((int) zIndex);
    }
  }

  public void setOpacity(float opacity) {
    this.opacity = opacity;
    if (marker != null) {
      marker.setAlpha(opacity);
    }
  }

  public void setCalloutView(BaiduMapCallout callout) {
    this.calloutView = callout;
  }

  public void showCallout() {
    if (map == null || marker == null || calloutView == null) {
      return;
    }
    calloutView.measure(
        MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED),
        MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
    calloutView.layout(
        0,
        0,
        Math.max(calloutView.getMeasuredWidth(), 1),
        Math.max(calloutView.getMeasuredHeight(), 1));
    Bitmap bitmap =
        Bitmap.createBitmap(
            Math.max(calloutView.getMeasuredWidth(), 1),
            Math.max(calloutView.getMeasuredHeight(), 1),
            Bitmap.Config.ARGB_8888);
    Canvas canvas = new Canvas(bitmap);
    calloutView.draw(canvas);
    InfoWindow window =
        new InfoWindow(BitmapDescriptorFactory.fromBitmap(bitmap), position, -100, null);
    map.showInfoWindow(window);
  }

  private BitmapDescriptor buildDefaultIcon() {
    float density = getResources().getDisplayMetrics().density;
    int width = Math.max(24, Math.round(28 * density));
    int height = Math.max(32, Math.round(40 * density));
    Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
    Canvas canvas = new Canvas(bitmap);
    Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    paint.setColor(pinColor);
    float cx = width / 2f;
    float cy = height * 0.38f;
    float radius = width * 0.32f;
    canvas.drawCircle(cx, cy, radius, paint);
    Path path = new Path();
    path.moveTo(cx - radius * 0.65f, cy + radius * 0.35f);
    path.lineTo(cx, height * 0.92f);
    path.lineTo(cx + radius * 0.65f, cy + radius * 0.35f);
    path.close();
    canvas.drawPath(path, paint);
    paint.setColor(0xFFFFFFFF);
    canvas.drawCircle(cx, cy, radius * 0.38f, paint);
    return BitmapDescriptorFactory.fromBitmap(bitmap);
  }

  @Override
  public void addView(View child, int index) {
    if (child instanceof BaiduMapCallout) {
      calloutView = (BaiduMapCallout) child;
      return;
    }
    customView = child;
    super.addView(child, index);
  }

  @Override
  public void addToMap(BaiduMap map) {
    this.map = map;
    BitmapDescriptor descriptor = icon != null ? icon : buildDefaultIcon();
    options =
        new MarkerOptions()
            .position(position)
            .title(title)
            .draggable(draggable)
            .rotate(rotation)
            .flat(flat)
            .zIndex((int) zIndex)
            .alpha(opacity)
            .anchor(anchorX, anchorY)
            .icon(descriptor);
    marker = (Marker) map.addOverlay(options);
  }

  @Override
  public void removeFromMap(BaiduMap map) {
    if (marker != null) {
      marker.remove();
      marker = null;
    }
    this.map = null;
  }

  @Override
  public Object getFeature() {
    return marker;
  }
}
