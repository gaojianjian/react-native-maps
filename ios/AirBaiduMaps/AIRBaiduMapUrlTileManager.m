#import "AIRBaiduMapUrlTileManager.h"
#import "AIRBaiduMapUrlTile.h"
@implementation AIRBaiduMapUrlTileManager
RCT_EXPORT_MODULE(AIRBaiduMapUrlTile)
- (UIView *)view { return [AIRBaiduMapUrlTile new]; }
RCT_EXPORT_VIEW_PROPERTY(urlTemplate, NSString)
@end
