#import "AIRBaiduMapCalloutSubviewManager.h"
#import "AIRBaiduMapCalloutSubview.h"
@implementation AIRBaiduMapCalloutSubviewManager
RCT_EXPORT_MODULE(AIRBaiduMapCalloutSubview)
- (UIView *)view { return [AIRBaiduMapCalloutSubview new]; }
@end
