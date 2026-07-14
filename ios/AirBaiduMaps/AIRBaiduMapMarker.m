#import "AIRBaiduMapMarker.h"
#import "AIRBaiduMap.h"
#import "AIRBaiduMapCallout.h"
#import <React/UIView+React.h>

@implementation AIRBaiduMapMarker {
  AIRBaiduMap *_map;
}

- (instancetype)init {
  if ((self = [super init])) {
    _annotation = [BMKPointAnnotation new];
    _opacity = 1;
    _anchor = CGPointMake(0.5, 1);
  }
  return self;
}

- (void)setCoordinate:(CLLocationCoordinate2D)coordinate {
  _annotation.coordinate = coordinate;
}
- (void)setTitle:(NSString *)title {
  _annotation.title = title;
  self.identifier = title;
}

- (void)insertReactSubview:(UIView *)subview atIndex:(NSInteger)atIndex {
  if ([subview isKindOfClass:[AIRBaiduMapCallout class]]) {
    self.calloutView = (AIRBaiduMapCallout *)subview;
  } else {
    [super insertReactSubview:subview atIndex:atIndex];
  }
}

- (void)addToMap:(AIRBaiduMap *)map {
  _map = map;
  [map addAnnotation:_annotation];
}

- (void)removeFromMap:(AIRBaiduMap *)map {
  [map removeAnnotation:_annotation];
  _map = nil;
}

- (BMKAnnotationView *)getAnnotationView:(BMKMapView *)mapView {
  static NSString *reuse = @"AIRBaiduMapMarker";
  BMKPinAnnotationView *view = (BMKPinAnnotationView *)[mapView dequeueReusableAnnotationViewWithIdentifier:reuse];
  if (!view) {
    view = [[BMKPinAnnotationView alloc] initWithAnnotation:_annotation reuseIdentifier:reuse];
  }
  view.annotation = _annotation;
  view.draggable = self.draggable;
  view.alpha = self.opacity;
  view.canShowCallout = self.calloutView != nil;
  return view;
}

@end
