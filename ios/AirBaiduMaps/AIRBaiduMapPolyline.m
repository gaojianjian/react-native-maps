#import "AIRBaiduMapPolyline.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapPolyline {
  NSArray *_coordinates;
  AIRBaiduMap *_map;
}
- (instancetype)init {
  if ((self = [super init])) {
    _strokeColor = UIColor.blackColor;
    _strokeWidth = 1;
  }
  return self;
}
- (void)setCoordinates:(NSArray *)coordinates {
  _coordinates = coordinates;
  if (_coordinates.count == 0) return;
  CLLocationCoordinate2D *coords = malloc(sizeof(CLLocationCoordinate2D) * _coordinates.count);
  for (NSUInteger i = 0; i < _coordinates.count; i++) {
    NSDictionary *c = _coordinates[i];
    coords[i] = CLLocationCoordinate2DMake([c[@"latitude"] doubleValue], [c[@"longitude"] doubleValue]);
  }
  self.overlay = [BMKPolyline polylineWithCoordinates:coords count:_coordinates.count];
  free(coords);
  if (_map) { [_map removeOverlay:self.overlay]; [_map addOverlay:self.overlay]; }
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; if (self.overlay) [map addOverlay:self.overlay]; }
- (void)removeFromMap:(AIRBaiduMap *)map { if (self.overlay) [map removeOverlay:self.overlay]; _map = nil; }
- (BMKOverlayView *)viewForOverlay {
  BMKPolylineView *v = [[BMKPolylineView alloc] initWithPolyline:self.overlay];
  v.strokeColor = self.strokeColor;
  v.lineWidth = self.strokeWidth;
  return v;
}
@end
