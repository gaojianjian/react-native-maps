#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKTileLayer.h>
@class AIRBaiduMap;
@interface AIRBaiduMapLocalTile : UIView
@property (nonatomic, strong) BMKLocalTileLayer *overlay;
@property (nonatomic, copy) NSString *pathTemplate;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
@end
