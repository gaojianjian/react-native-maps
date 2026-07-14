#import "AIRBaiduMapHeatmapManager.h"
#import "AIRBaiduMapHeatmap.h"
@implementation AIRBaiduMapHeatmapManager
RCT_EXPORT_MODULE(AIRBaiduMapHeatmap)
- (UIView *)view { return [AIRBaiduMapHeatmap new]; }
RCT_EXPORT_VIEW_PROPERTY(radius, int)
RCT_EXPORT_VIEW_PROPERTY(opacity, double)
RCT_CUSTOM_VIEW_PROPERTY(points, NSArray, AIRBaiduMapHeatmap) { [view setPoints:json]; }
@end
