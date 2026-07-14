#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKHeatMap.h>
@class AIRBaiduMap;
@interface AIRBaiduMapHeatmap : UIView
@property (nonatomic, strong) BMKHeatMap *heatMap;
@property (nonatomic, assign) int radius;
@property (nonatomic, assign) double opacity;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
@end
