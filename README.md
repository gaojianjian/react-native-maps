# react-native-maps（勤策本地包）

基于官方 [react-native-maps](https://github.com/react-native-maps/react-native-maps)，在**同一套 `MapView` / 覆盖物 API** 上增加百度地图 Provider，满足国内百度 + 出海 Google / Apple 的双轨需求。

不新增额外组件：业务侧继续使用 `MapView`、`Marker`、`Polyline` 等，通过 `provider` 切换底图。

## 快速开始

```jsx
import MapView, {
  Marker,
  Polyline,
  Polygon,
  Circle,
  PROVIDER_BAIDU,
  PROVIDER_GOOGLE,
} from 'react-native-maps'

// 国内：百度（坐标为 BD-09）
<MapView
  provider={PROVIDER_BAIDU}
  style={{ flex: 1 }}
  initialRegion={{
    latitude: 39.915,
    longitude: 116.404,
    latitudeDelta: 0.04,
    longitudeDelta: 0.04,
  }}>
  <Marker
    coordinate={{ latitude: 39.915, longitude: 116.404 }}
    title="天安门"
  />
</MapView>

// 出海：Google（Android 默认也是 Google；iOS 需挂 Google subspec）
<MapView provider={PROVIDER_GOOGLE} style={{ flex: 1 }} ... />
```

常量：

| 常量 | 值 | 说明 |
|------|----|------|
| `PROVIDER_BAIDU` | `'baidu'` | 百度地图 |
| `PROVIDER_GOOGLE` | `'google'` | Google 地图 |
| `PROVIDER_DEFAULT` | `undefined` | Android→Google；iOS→Apple MapKit |

Demo 入口：`demo` 模块 → 组件 Demo → **地图 Maps**（`DemoMap`）。

## Provider 能力对照

| Provider | Android | iOS | 备注 |
|----------|---------|-----|------|
| `baidu` | 百度 LBS SDK | 百度 Map SDK | 宿主 App 需已集成并初始化 SDK |
| `google` | Google Maps SDK | Google Maps SDK | iOS 需 `react-native-maps/Google` |
| 默认 | Google Maps SDK | Apple MapKit | 与官方行为一致 |

## 支持的覆盖物（百度）

| 组件 | 说明 |
|------|------|
| `MapView` | 底图、region/camera、手势、常用事件 |
| `Marker` / `Callout` | 标注与气泡（无图时自动画默认红点 pin） |
| `Polyline` | 折线（线宽按屏幕密度换算） |
| `Polygon` | 多边形 |
| `Circle` | 圆（radius 单位：米） |
| `Overlay` | 地面图 GroundOverlay |
| `UrlTile` / `WMSTile` / `LocalTile` | 瓦片层 |
| `Heatmap` | 热力图 |
| `Geojson` | JS 层组合，无独立原生组件 |

`CalloutSubview`：iOS 支持，Android 不支持（与官方 Google 行为一致）。

## 宿主环境要求（勤策）

### Android

- JAR：`android/app/libs/BaiduLBS_V9.6.6_*.jar`
- `.so`：`android/app/src/main/jniLibs`
- 已在宿主内调用 `SDKInitializer`（如 `BaiDuMapUtils`）

本包对百度 JAR 使用 `compileOnly`，不二次打入 AAR，避免与壳工程冲突。

### iOS

- Framework：`ios/Vendor/BaiduMap6.6.7`
- 宿主已启动 `BMKMapManager`（如 `gaeaAppDelegate`）

Podfile 中确保引入百度 subspec（勤策已配置）：

```ruby
pod 'react-native-maps/Baidu', :path => '../node_modules/react-native-maps'
```

出海还需 Google 时：

```ruby
pod 'react-native-maps', :path => '../node_modules/react-native-maps', :subspecs => ['Maps', 'Google', 'Baidu']
```

安装后执行：

```bash
cd ios && bundle exec pod install
```

## 工程接入（本仓库）

根目录 `package.json`：

```json
"react-native-maps": "file:./react-native-maps"
```

`postinstall` 通过 `scripts/link-local-packages.js` 将包软链到 `node_modules/react-native-maps`，改本地源码即可立即生效。

## 坐标说明（重要）

| Provider | 坐标系 |
|----------|--------|
| 百度 | **BD-09** |
| Google / Apple | 一般 **WGS84**；国内 Google 数据可能为 GCJ-02 |

从定位桥（`getLocation`）拿到的 WGS84/GCJ-02 **不要直接**喂给百度 Marker，需先转为 BD-09，否则会出现整体偏移。

Google 专有属性（如 `googleMapId`、`liteMode`、室内层切换）在百度 Provider 下为 no-op。

## 目录结构

```
react-native-maps/
├── src/                 # JS/TS（含 provider=baidu 路由）
├── android/
│   └── src/main/java/
│       ├── com/rnmaps/maps/     # 官方 Google 栈
│       ├── com/rnmaps/fabric/   # New Arch Fabric
│       └── com/rnmaps/baidu/    # 百度 AIRBaiduMap* Paper/Interop
├── ios/
│   ├── AirMaps/         # Apple
│   ├── AirGoogleMaps/   # Google
│   └── AirBaiduMaps/    # 百度
├── react-native-maps.podspec
└── react-native.config.js
```

百度路径使用 Paper 名：`AIRBaiduMap`、`AIRBaiduMapMarker`、`AIRBaiduMapPolyline` 等，在 New Architecture 宿主中走 Interop，无需再维护一套 Fabric Codegen。

## 实现注意

1. `provider="baidu"` 时 JS 侧会走 `AIRBaiduMap`，不等待（或兜底）`onMapReady` 再挂载子覆盖物，避免 New Arch 下事件丢失导致点线面不渲染。
2. 百度 Marker 未传 `image` 时会生成默认气泡图标，避免「无 icon 不显示」。
3. 折线/多边形线宽按 `density` 换算像素，与 RN Maps 视觉接近。

## 版本

当前基于上游 `1.29.0`，面向勤策 RN `0.82` + New Architecture。
