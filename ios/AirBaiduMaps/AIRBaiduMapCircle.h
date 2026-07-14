#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKCircle.h>
#import <BaiduMapAPI_Map/BMKCircleView.h>
@class AIRBaiduMap;
@interface AIRBaiduMapCircle : UIView
@property (nonatomic, strong) BMKCircle *overlay;
@property (nonatomic, strong) UIColor *fillColor;
@property (nonatomic, strong) UIColor *strokeColor;
@property (nonatomic, assign) CGFloat strokeWidth;
@property (nonatomic, assign) double radius;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
- (BMKOverlayView *)viewForOverlay;
@end
