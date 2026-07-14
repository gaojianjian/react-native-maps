#import "AIRBaiduMapCalloutManager.h"
#import "AIRBaiduMapCallout.h"
@implementation AIRBaiduMapCalloutManager
RCT_EXPORT_MODULE(AIRBaiduMapCallout)
- (UIView *)view { return [AIRBaiduMapCallout new]; }
RCT_EXPORT_VIEW_PROPERTY(tooltip, BOOL)
@end
