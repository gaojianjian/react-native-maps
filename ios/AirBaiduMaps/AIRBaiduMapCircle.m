#import "AIRBaiduMapCircle.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapCircle {
  CLLocationCoordinate2D _center;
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
- (void)setCenterCoordinate:(CLLocationCoordinate2D)center {
  _center = center;
  self.overlay = [BMKCircle circleWithCenterCoordinate:_center radius:self.radius];
}
- (void)setRadius:(double)radius {
  _radius = radius;
  if (_center.latitude != 0 || _center.longitude != 0) {
    self.overlay = [BMKCircle circleWithCenterCoordinate:_center radius:radius];
  }
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; if (self.overlay) [map addOverlay:self.overlay]; }
- (void)removeFromMap:(AIRBaiduMap *)map { if (self.overlay) [map removeOverlay:self.overlay]; }
- (BMKOverlayView *)viewForOverlay {
  BMKCircleView *v = [[BMKCircleView alloc] initWithCircle:self.overlay];
  v.fillColor = self.fillColor; v.strokeColor = self.strokeColor; v.lineWidth = self.strokeWidth;
  return v;
}
@end
