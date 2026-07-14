#import "AIRBaiduMapOverlay.h"
#import "AIRBaiduMap.h"
#import <BaiduMapAPI_Map/BMKGroundOverlayView.h>
@implementation AIRBaiduMapOverlay {
  AIRBaiduMap *_map;
  UIImage *_image;
  CLLocationCoordinate2D _sw, _ne;
}
- (void)setBoundsArr:(NSArray *)bounds {
  if (bounds.count < 2) return;
  NSDictionary *sw = bounds[0], *ne = bounds[1];
  _sw = CLLocationCoordinate2DMake([sw[@"latitude"] doubleValue], [sw[@"longitude"] doubleValue]);
  _ne = CLLocationCoordinate2DMake([ne[@"latitude"] doubleValue], [ne[@"longitude"] doubleValue]);
  [self rebuild];
}
- (void)setImageUri:(NSString *)uri {
  if ([uri hasPrefix:@"http"]) {
    dispatch_async(dispatch_get_global_queue(DISPATCH_QUEUE_PRIORITY_DEFAULT, 0), ^{
      NSData *data = [NSData dataWithContentsOfURL:[NSURL URLWithString:uri]];
      UIImage *img = [UIImage imageWithData:data];
      dispatch_async(dispatch_get_main_queue(), ^{ self->_image = img; [self rebuild]; });
    });
  } else {
    _image = [UIImage imageWithContentsOfFile:uri];
    [self rebuild];
  }
}
- (void)rebuild {
  if (!_image) return;
  BMKCoordinateBounds b;
  b.southWest = _sw; b.northEast = _ne;
  self.overlay = [BMKGroundOverlay groundOverlayWithBounds:b icon:_image];
  if (_map && self.overlay) { [_map addOverlay:self.overlay]; }
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; if (self.overlay) [map addOverlay:self.overlay]; }
- (void)removeFromMap:(AIRBaiduMap *)map { if (self.overlay) [map removeOverlay:self.overlay]; }
- (BMKOverlayView *)viewForOverlay {
  return [[BMKGroundOverlayView alloc] initWithGroundOverlay:self.overlay];
}
@end
