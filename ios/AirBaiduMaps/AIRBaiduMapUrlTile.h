#import <UIKit/UIKit.h>
#import <BaiduMapAPI_Map/BMKTileLayer.h>
@class AIRBaiduMap;
@interface AIRBaiduMapUrlTile : UIView
@property (nonatomic, strong) BMKURLTileLayer *overlay;
@property (nonatomic, copy) NSString *urlTemplate;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
@end
