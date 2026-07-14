#import "AIRBaiduMapUrlTile.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapUrlTile {
  AIRBaiduMap *_map;
}
- (void)setUrlTemplate:(NSString *)urlTemplate {
  _urlTemplate = [urlTemplate copy];
  self.overlay = [BMKURLTileLayer URLTileLayerWithURL:_urlTemplate];
}
- (void)addToMap:(AIRBaiduMap *)map { _map = map; if (self.overlay) [map addOverlay:self.overlay]; }
- (void)removeFromMap:(AIRBaiduMap *)map { if (self.overlay) [map removeOverlay:self.overlay]; }
@end
