#import "AIRBaiduMapMarkerManager.h"
#import "AIRBaiduMapMarker.h"
#import <React/RCTConvert.h>

@implementation AIRBaiduMapMarkerManager
RCT_EXPORT_MODULE(AIRBaiduMapMarker)
- (UIView *)view { return [AIRBaiduMapMarker new]; }
RCT_EXPORT_VIEW_PROPERTY(identifier, NSString)
RCT_EXPORT_VIEW_PROPERTY(title, NSString)
RCT_EXPORT_VIEW_PROPERTY(draggable, BOOL)
RCT_EXPORT_VIEW_PROPERTY(rotation, float)
RCT_EXPORT_VIEW_PROPERTY(opacity, float)
RCT_CUSTOM_VIEW_PROPERTY(coordinate, NSDictionary, AIRBaiduMapMarker) {
  if (!json) return;
  view.annotation.coordinate = CLLocationCoordinate2DMake([json[@"latitude"] doubleValue], [json[@"longitude"] doubleValue]);
}
RCT_CUSTOM_VIEW_PROPERTY(anchor, NSDictionary, AIRBaiduMapMarker) {
  if (!json) return;
  view.anchor = CGPointMake([json[@"x"] doubleValue], [json[@"y"] doubleValue]);
}
@end
