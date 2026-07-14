#import <UIKit/UIKit.h>
#import <React/RCTComponent.h>
#import <BaiduMapAPI_Map/BMKMapView.h>
#import <BaiduMapAPI_Map/BMKPointAnnotation.h>
#import <BaiduMapAPI_Map/BMKPinAnnotationView.h>

@class AIRBaiduMap;
@class AIRBaiduMapCallout;

@interface AIRBaiduMapMarker : UIView
@property (nonatomic, strong) BMKPointAnnotation *annotation;
@property (nonatomic, strong) AIRBaiduMapCallout *calloutView;
@property (nonatomic, copy) NSString *identifier;
@property (nonatomic, assign) BOOL draggable;
@property (nonatomic, assign) float rotation;
@property (nonatomic, assign) float opacity;
@property (nonatomic, assign) CGPoint anchor;
- (void)addToMap:(AIRBaiduMap *)map;
- (void)removeFromMap:(AIRBaiduMap *)map;
- (BMKAnnotationView *)getAnnotationView:(BMKMapView *)mapView;
@end
