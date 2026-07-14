#import "AIRBaiduMapLocalTileManager.h"
#import "AIRBaiduMapLocalTile.h"
@implementation AIRBaiduMapLocalTileManager
RCT_EXPORT_MODULE(AIRBaiduMapLocalTile)
- (UIView *)view { return [AIRBaiduMapLocalTile new]; }
RCT_EXPORT_VIEW_PROPERTY(pathTemplate, NSString)
@end
