#import "AIRBaiduMap.h"
#import "AIRBaiduMapMarker.h"
#import "AIRBaiduMapPolyline.h"
#import "AIRBaiduMapPolygon.h"
#import "AIRBaiduMapCircle.h"
#import "AIRBaiduMapOverlay.h"
#import "AIRBaiduMapUrlTile.h"
#import "AIRBaiduMapHeatmap.h"
#import <React/UIView+React.h>
#import <BaiduMapAPI_Base/BMKUserLocation.h>

@implementation AIRBaiduMap {
  BOOL _initialRegionSet;
  BOOL _hasMapReady;
}

- (instancetype)init {
  if ((self = [super init])) {
    self.delegate = self;
    _reactSubviews = [NSMutableArray new];
  }
  return self;
}

- (void)insertReactSubview:(id<RCTComponent>)subview atIndex:(NSInteger)atIndex {
  if (![self.reactSubviews containsObject:subview]) {
    [self.reactSubviews insertObject:(UIView *)subview atIndex:MIN(atIndex, self.reactSubviews.count)];
  }
  if ([subview isKindOfClass:[AIRBaiduMapMarker class]]) {
    [(AIRBaiduMapMarker *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapPolyline class]]) {
    [(AIRBaiduMapPolyline *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapPolygon class]]) {
    [(AIRBaiduMapPolygon *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapCircle class]]) {
    [(AIRBaiduMapCircle *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapOverlay class]]) {
    [(AIRBaiduMapOverlay *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapUrlTile class]]) {
    [(AIRBaiduMapUrlTile *)subview addToMap:self];
  } else if ([subview isKindOfClass:[AIRBaiduMapHeatmap class]]) {
    [(AIRBaiduMapHeatmap *)subview addToMap:self];
  }
}

- (void)removeReactSubview:(id<RCTComponent>)subview {
  [self.reactSubviews removeObject:(UIView *)subview];
  if ([subview respondsToSelector:@selector(removeFromMap:)]) {
    [(id)subview removeFromMap:self];
  }
}

- (NSDictionary *)regionDictFromStatus {
  BMKCoordinateRegion region = self.region;
  return @{
    @"latitude": @(region.center.latitude),
    @"longitude": @(region.center.longitude),
    @"latitudeDelta": @(region.span.latitudeDelta),
    @"longitudeDelta": @(region.span.longitudeDelta),
  };
}

- (void)mapViewDidFinishLoading:(BMKMapView *)mapView {
  if (!_hasMapReady) {
    _hasMapReady = YES;
    if (self.onMapReady) self.onMapReady(@{});
    if (self.onMapLoaded) self.onMapLoaded(@{});
  }
}

- (void)mapView:(BMKMapView *)mapView onClickedMapBlank:(CLLocationCoordinate2D)coordinate {
  if (self.onPress) {
    self.onPress(@{
      @"coordinate": @{ @"latitude": @(coordinate.latitude), @"longitude": @(coordinate.longitude) },
      @"action": @"press",
    });
  }
}

- (void)mapview:(BMKMapView *)mapView onLongClick:(CLLocationCoordinate2D)coordinate {
  if (self.onLongPress) {
    self.onLongPress(@{
      @"coordinate": @{ @"latitude": @(coordinate.latitude), @"longitude": @(coordinate.longitude) },
      @"action": @"long-press",
    });
  }
}

- (void)mapView:(BMKMapView *)mapView regionWillChangeAnimated:(BOOL)animated {
  if (self.onRegionChangeStart) {
    NSMutableDictionary *body = [[self regionDictFromStatus] mutableCopy];
    body[@"isGesture"] = @(!animated);
    self.onRegionChangeStart(body);
  }
}

- (void)mapView:(BMKMapView *)mapView regionDidChangeAnimated:(BOOL)animated {
  NSMutableDictionary *body = [[self regionDictFromStatus] mutableCopy];
  body[@"isGesture"] = @YES;
  if (self.onRegionChange) self.onRegionChange(body);
  if (self.onRegionChangeComplete) self.onRegionChangeComplete(body);
}

- (void)mapView:(BMKMapView *)mapView onClickedBMKOverlayView:(BMKOverlayView *)overlayView {}

- (void)mapView:(BMKMapView *)mapView didSelectAnnotationView:(BMKAnnotationView *)view {
  if (self.onMarkerPress && [view.annotation isKindOfClass:[BMKPointAnnotation class]]) {
    BMKPointAnnotation *ann = (BMKPointAnnotation *)view.annotation;
    self.onMarkerPress(@{
      @"action": @"marker-press",
      @"id": ann.title ?: @"",
      @"coordinate": @{
        @"latitude": @(ann.coordinate.latitude),
        @"longitude": @(ann.coordinate.longitude),
      },
    });
  }
}

- (BMKAnnotationView *)mapView:(BMKMapView *)mapView viewForAnnotation:(id<BMKAnnotation>)annotation {
  for (UIView *sub in self.reactSubviews) {
    if ([sub isKindOfClass:[AIRBaiduMapMarker class]]) {
      AIRBaiduMapMarker *marker = (AIRBaiduMapMarker *)sub;
      if (marker.annotation == annotation) {
        return [marker getAnnotationView:mapView];
      }
    }
  }
  return nil;
}

- (BMKOverlayView *)mapView:(BMKMapView *)mapView viewForOverlay:(id<BMKOverlay>)overlay {
  for (UIView *sub in self.reactSubviews) {
    if ([sub respondsToSelector:@selector(overlay)] && [sub respondsToSelector:@selector(viewForOverlay)]) {
      if ([(id)sub overlay] == overlay) {
        return [(id)sub viewForOverlay];
      }
    }
  }
  return nil;
}

@end
