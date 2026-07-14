#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKPolygon.h>
#import <BaiduMapAPI_Map/BMKPolygonView.h>
@class AIRBaiduMap;
@interface AIRBaiduMapPolygon : UIView
@property (nonatomic, strong) BMKPolygon *overlay;
@property (nonatomic, strong) UIColor *fillColor;
@property (nonatomic, strong) UIColor *strokeColor;
@property (nonatomic, assign) CGFloat strokeWidth;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
- (BMKOverlayView *)viewForOverlay;
@end
