#import "AIRBaiduMapManager.h"
#import "AIRBaiduMap.h"
#import <React/RCTUIManager.h>
#import <React/RCTConvert.h>
#import <BaiduMapAPI_Map/BMKMapView.h>
#import <BaiduMapAPI_Base/BMKTypes.h>

@implementation AIRBaiduMapManager

RCT_EXPORT_MODULE(AIRBaiduMap)

- (UIView *)view {
  return [AIRBaiduMap new];
}

RCT_EXPORT_VIEW_PROPERTY(onPress, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onLongPress, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onMapReady, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onMapLoaded, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onRegionChange, RCTDirectEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onRegionChangeStart, RCTDirectEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onRegionChangeComplete, RCTDirectEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onMarkerPress, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onPoiClick, RCTBubblingEventBlock)
RCT_EXPORT_VIEW_PROPERTY(onPanDrag, RCTDirectEventBlock)
RCT_EXPORT_VIEW_PROPERTY(handlePanDrag, BOOL)
RCT_EXPORT_VIEW_PROPERTY(showsUserLocation, BOOL)
RCT_EXPORT_VIEW_PROPERTY(zoomEnabled, BOOL)
RCT_EXPORT_VIEW_PROPERTY(scrollEnabled, BOOL)
RCT_EXPORT_VIEW_PROPERTY(rotateEnabled, BOOL)
RCT_EXPORT_VIEW_PROPERTY(showsTraffic, BOOL)

RCT_CUSTOM_VIEW_PROPERTY(mapType, NSString, AIRBaiduMap) {
  NSString *type = json ? [RCTConvert NSString:json] : @"standard";
  if ([type isEqualToString:@"satellite"]) {
    view.mapType = BMKMapTypeSatellite;
  } else {
    view.mapType = BMKMapTypeStandard;
  }
}

RCT_CUSTOM_VIEW_PROPERTY(region, NSDictionary, AIRBaiduMap) {
  if (!json) return;
  CLLocationCoordinate2D center = CLLocationCoordinate2DMake(
    [json[@"latitude"] doubleValue], [json[@"longitude"] doubleValue]);
  BMKCoordinateSpan span = BMKCoordinateSpanMake(
    [json[@"latitudeDelta"] doubleValue], [json[@"longitudeDelta"] doubleValue]);
  [view setRegion:BMKCoordinateRegionMake(center, span) animated:NO];
}

RCT_CUSTOM_VIEW_PROPERTY(initialRegion, NSDictionary, AIRBaiduMap) {
  if (!json) return;
  CLLocationCoordinate2D center = CLLocationCoordinate2DMake(
    [json[@"latitude"] doubleValue], [json[@"longitude"] doubleValue]);
  BMKCoordinateSpan span = BMKCoordinateSpanMake(
    [json[@"latitudeDelta"] doubleValue], [json[@"longitudeDelta"] doubleValue]);
  [view setRegion:BMKCoordinateRegionMake(center, span) animated:NO];
}

RCT_CUSTOM_VIEW_PROPERTY(camera, NSDictionary, AIRBaiduMap) {
  if (!json) return;
  NSDictionary *center = json[@"center"];
  if (center) {
    CLLocationCoordinate2D c = CLLocationCoordinate2DMake(
      [center[@"latitude"] doubleValue], [center[@"longitude"] doubleValue]);
    float zoom = json[@"zoom"] ? [json[@"zoom"] floatValue] : view.zoomLevel;
    [view setCenterCoordinate:c animated:NO];
    view.zoomLevel = zoom;
  }
}

RCT_EXPORT_METHOD(animateToRegion:(nonnull NSNumber *)reactTag region:(NSDictionary *)region duration:(nonnull NSNumber *)duration) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]] || !region) return;
    CLLocationCoordinate2D center = CLLocationCoordinate2DMake(
      [region[@"latitude"] doubleValue], [region[@"longitude"] doubleValue]);
    BMKCoordinateSpan span = BMKCoordinateSpanMake(
      [region[@"latitudeDelta"] doubleValue], [region[@"longitudeDelta"] doubleValue]);
    [view setRegion:BMKCoordinateRegionMake(center, span) animated:duration.doubleValue > 0];
  }];
}

RCT_EXPORT_METHOD(setCamera:(nonnull NSNumber *)reactTag camera:(NSDictionary *)camera) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]] || !camera) return;
    NSDictionary *center = camera[@"center"];
    if (center) {
      CLLocationCoordinate2D c = CLLocationCoordinate2DMake(
        [center[@"latitude"] doubleValue], [center[@"longitude"] doubleValue]);
      [view setCenterCoordinate:c animated:NO];
    }
    if (camera[@"zoom"]) view.zoomLevel = [camera[@"zoom"] floatValue];
  }];
}

RCT_EXPORT_METHOD(animateCamera:(nonnull NSNumber *)reactTag camera:(NSDictionary *)camera duration:(nonnull NSNumber *)duration) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]] || !camera) return;
    NSDictionary *center = camera[@"center"];
    if (center) {
      CLLocationCoordinate2D c = CLLocationCoordinate2DMake(
        [center[@"latitude"] doubleValue], [center[@"longitude"] doubleValue]);
      [view setCenterCoordinate:c animated:duration.doubleValue > 0];
    }
    if (camera[@"zoom"]) view.zoomLevel = [camera[@"zoom"] floatValue];
  }];
}

RCT_EXPORT_METHOD(fitToCoordinates:(nonnull NSNumber *)reactTag
                  coordinates:(NSArray *)coordinates
                  edgePadding:(NSDictionary *)edgePadding
                  animated:(BOOL)animated) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]] || coordinates.count == 0) return;
    CLLocationCoordinate2D *coords = (CLLocationCoordinate2D *)malloc(sizeof(CLLocationCoordinate2D) * coordinates.count);
    for (NSUInteger i = 0; i < coordinates.count; i++) {
      NSDictionary *c = coordinates[i];
      coords[i] = CLLocationCoordinate2DMake([c[@"latitude"] doubleValue], [c[@"longitude"] doubleValue]);
    }
    BMKMapRect rect = BMKMapRectMake(0, 0, 0, 0);
    // use region fitting via annotations
    NSMutableArray *anns = [NSMutableArray new];
    for (NSUInteger i = 0; i < coordinates.count; i++) {
      BMKPointAnnotation *a = [BMKPointAnnotation new];
      a.coordinate = coords[i];
      [anns addObject:a];
    }
    free(coords);
    [view showAnnotations:anns animated:animated];
  }];
}

RCT_EXPORT_METHOD(fitToElements:(nonnull NSNumber *)reactTag edgePadding:(NSDictionary *)edgePadding animated:(BOOL)animated) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]]) return;
    [view showAnnotations:view.annotations animated:animated];
  }];
}

RCT_EXPORT_METHOD(fitToSuppliedMarkers:(nonnull NSNumber *)reactTag markers:(NSArray *)markers edgePadding:(NSDictionary *)edgePadding animated:(BOOL)animated) {
  [self.bridge.uiManager addUIBlock:^(__unused RCTUIManager *uiManager, NSDictionary<NSNumber *, UIView *> *viewRegistry) {
    AIRBaiduMap *view = (AIRBaiduMap *)viewRegistry[reactTag];
    if (![view isKindOfClass:[AIRBaiduMap class]]) return;
    NSMutableArray *matched = [NSMutableArray new];
    for (id<BMKAnnotation> ann in view.annotations) {
      if ([ann respondsToSelector:@selector(title)] && [markers containsObject:ann.title]) {
        [matched addObject:ann];
      }
    }
    if (matched.count) [view showAnnotations:matched animated:animated];
  }];
}

RCT_EXPORT_METHOD(setMapBoundaries:(nonnull NSNumber *)reactTag northEast:(NSDictionary *)northEast southWest:(NSDictionary *)southWest) {
  // Baidu limit region not 1:1; no-op
}

RCT_EXPORT_METHOD(setIndoorActiveLevelIndex:(nonnull NSNumber *)reactTag activeLevelIndex:(nonnull NSNumber *)index) {
}

@end
