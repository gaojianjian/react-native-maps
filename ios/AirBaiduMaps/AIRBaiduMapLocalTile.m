#import "AIRBaiduMapLocalTile.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapLocalTile {
  AIRBaiduMap *_map;
}
- (void)setPathTemplate:(NSString *)pathTemplate {
  _pathTemplate = [pathTemplate copy];
  // BMKLocalTileLayer subclass may require custom implementation; use URL layer with file:// when possible
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; }
- (void)removeFromMap:(AIRBaiduMap *)map { _map = nil; }
@end
