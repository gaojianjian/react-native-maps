#import "AIRBaiduMapWMSTileManager.h"
#import "AIRBaiduMapWMSTile.h"
@implementation AIRBaiduMapWMSTileManager
RCT_EXPORT_MODULE(AIRBaiduMapWMSTile)
- (UIView *)view { return [AIRBaiduMapWMSTile new]; }
RCT_EXPORT_VIEW_PROPERTY(urlTemplate, NSString)
@end
