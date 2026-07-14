#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKPolyline.h>
#import <BaiduMapAPI_Map/BMKPolylineView.h>
@class AIRBaiduMap;
@interface AIRBaiduMapPolyline : UIView
@property (nonatomic, strong) BMKPolyline *overlay;
@property (nonatomic, strong) UIColor *strokeColor;
@property (nonatomic, assign) CGFloat strokeWidth;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
- (BMKOverlayView *)viewForOverlay;
@end
