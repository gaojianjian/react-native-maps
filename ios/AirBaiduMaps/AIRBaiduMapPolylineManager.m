#import "AIRBaiduMapPolylineManager.h"
#import "AIRBaiduMapPolyline.h"
#import <React/RCTConvert.h>
@implementation AIRBaiduMapPolylineManager
RCT_EXPORT_MODULE(AIRBaiduMapPolyline)
- (UIView *)view { return [AIRBaiduMapPolyline new]; }
RCT_EXPORT_VIEW_PROPERTY(strokeWidth, CGFloat)
RCT_CUSTOM_VIEW_PROPERTY(coordinates, NSArray, AIRBaiduMapPolyline) { [view setCoordinates:json]; }
RCT_CUSTOM_VIEW_PROPERTY(strokeColor, UIColor, AIRBaiduMapPolyline) { view.strokeColor = [RCTConvert UIColor:json] ?: UIColor.blackColor; }
@end
