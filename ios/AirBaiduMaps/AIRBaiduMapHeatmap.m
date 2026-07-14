#import "AIRBaiduMapHeatmap.h"
#import "AIRBaiduMap.h"
@implementation AIRBaiduMapHeatmap {
  AIRBaiduMap *_map;
  NSArray *_points;
}
- (instancetype)init {
  if ((self = [super init])) {
    _radius = 20;
    _opacity = 0.7;
    _heatMap = [BMKHeatMap new];
  }
  return self;
}
- (void)setPoints:(NSArray *)points {
  _points = points;
  NSMutableArray *data = [NSMutableArray new];
  for (NSDictionary *p in points) {
    BMKHeatMapNode *node = [BMKHeatMapNode new];
    node.pt = CLLocationCoordinate2DMake([p[@"latitude"] doubleValue], [p[@"longitude"] doubleValue]);
    node.intensity = p[@"weight"] ? [p[@"weight"] doubleValue] : 1;
    [data addObject:node];
  }
  self.heatMap.mData = data;
  self.heatMap.mRadius = self.radius;
}
- (void)addToMap:(AIRBaiduMap *)map {
  _map = map;
  [map addHeatMap:self.heatMap];
}
- (void)removeFromMap:(AIRBaiduMap *)map {
  [map removeHeatMap];
  _map = nil;
}
@end
