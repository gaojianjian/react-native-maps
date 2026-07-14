#import "AIRBaiduMapPolygonManager.h"
#import "AIRBaiduMapPolygon.h"
#import <React/RCTConvert.h>
@implementation AIRBaiduMapPolygonManager
RCT_EXPORT_MODULE(AIRBaiduMapPolygon)
- (UIView *)view { return [AIRBaiduMapPolygon new]; }
RCT_EXPORT_VIEW_PROPERTY(strokeWidth, CGFloat)
RCT_CUSTOM_VIEW_PROPERTY(coordinates, NSArray, AIRBaiduMapPolygon) { [view setCoordinates:json]; }
RCT_CUSTOM_VIEW_PROPERTY(fillColor, UIColor, AIRBaiduMapPolygon) { view.fillColor = [RCTConvert UIColor:json] ?: UIColor.clearColor; }
RCT_CUSTOM_VIEW_PROPERTY(strokeColor, UIColor, AIRBaiduMapPolygon) { view.strokeColor = [RCTConvert UIColor:json] ?: UIColor.blackColor; }
@end
