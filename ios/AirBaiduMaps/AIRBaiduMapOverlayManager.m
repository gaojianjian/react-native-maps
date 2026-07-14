#import "AIRBaiduMapOverlayManager.h"
#import "AIRBaiduMapOverlay.h"
@implementation AIRBaiduMapOverlayManager
RCT_EXPORT_MODULE(AIRBaiduMapOverlay)
- (UIView *)view { return [AIRBaiduMapOverlay new]; }
RCT_CUSTOM_VIEW_PROPERTY(bounds, NSArray, AIRBaiduMapOverlay) { [view setBoundsArr:json]; }
RCT_CUSTOM_VIEW_PROPERTY(image, NSString, AIRBaiduMapOverlay) { [view setImageUri:json]; }
@end
