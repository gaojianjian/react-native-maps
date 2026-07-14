#import "AIRBaiduMapPolygon.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapPolygon {
  AIRBaiduMap *_map;
}
- (instancetype)init {
  if ((self = [super init])) {
    _fillColor = UIColor.clearColor;
    _strokeColor = UIColor.blackColor;
    _strokeWidth = 1;
  }
  return self;
}
- (void)setCoordinates:(NSArray *)coordinates {
  if (coordinates.count == 0) return;
  CLLocationCoordinate2D *coords = malloc(sizeof(CLLocationCoordinate2D) * coordinates.count);
  for (NSUInteger i = 0; i < coordinates.count; i++) {
    NSDictionary *c = coordinates[i];
    coords[i] = CLLocationCoordinate2DMake([c[@"latitude"] doubleValue], [c[@"longitude"] doubleValue]);
  }
  self.overlay = [BMKPolygon polygonWithCoordinates:coords count:coordinates.count];
  free(coords);
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; if (self.overlay) [map addOverlay:self.overlay]; }
- (void)removeFromMap:(AIRBaiduMap *)map { if (self.overlay) [map removeOverlay:self.overlay]; }
- (BMKOverlayView *)viewForOverlay {
  BMKPolygonView *v = [[BMKPolygonView alloc] initWithPolygon:self.overlay];
  v.fillColor = self.fillColor;
  v.strokeColor = self.strokeColor;
  v.lineWidth = self.strokeWidth;
  return v;
}
@end
