#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKGroundOverlay.h>
@class AIRBaiduMap;
@interface AIRBaiduMapOverlay : UIView
@property (nonatomic, strong) BMKGroundOverlay *overlay;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
- (BMKOverlayView *)viewForOverlay;
@end
