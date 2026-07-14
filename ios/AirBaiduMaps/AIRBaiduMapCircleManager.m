#import "AIRBaiduMapCircleManager.h"
#import "AIRBaiduMapCircle.h"
#import <React/RCTConvert.h>
@implementation AIRBaiduMapCircleManager
RCT_EXPORT_MODULE(AIRBaiduMapCircle)
- (UIView *)view { return [AIRBaiduMapCircle new]; }
RCT_EXPORT_VIEW_PROPERTY(radius, double)
RCT_EXPORT_VIEW_PROPERTY(strokeWidth, CGFloat)
RCT_CUSTOM_VIEW_PROPERTY(center, NSDictionary, AIRBaiduMapCircle) {
  if (!json) return;
  [view setCenterCoordinate:CLLocationCoordinate2DMake([json[@"latitude"] doubleValue], [json[@"longitude"] doubleValue])];
}
RCT_CUSTOM_VIEW_PROPERTY(fillColor, UIColor, AIRBaiduMapCircle) { view.fillColor = [RCTConvert UIColor:json] ?: UIColor.clearColor; }
RCT_CUSTOM_VIEW_PROPERTY(strokeColor, UIColor, AIRBaiduMapCircle) { view.strokeColor = [RCTConvert UIColor:json] ?: UIColor.blackColor; }
@end
