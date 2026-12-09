# Mint Weather · 薄荷天气

**基于 [Breezy Weather 6.2.2](https://github.com/breezy-weather/breezy-weather/tree/v6.2.2) 修改的 Android 天气应用。**
保留原项目版权、源码声明与 LGPL v3 许可证。本项目不是 Breezy Weather 官方发行版。

## 修改内容

- 桌面横向时钟天气组件：左侧时钟和日期，右侧天气图标、天气与温度，不显示地名。
- 针对小米 14 桌面调整字号、间距和最小高度，避免单行高度裁切。
- 内置柔和渐变天气图标，以及薄荷色云朵太阳应用图标。
- 中文名称“薄荷天气”，英文名称“Mint Weather”，跟随系统语言。
- 点击时间打开系统闹钟、日期打开日历、天气打开应用。
- 使用 Freenet 构建；组件直接使用本应用数据和后台更新，不需要独立组件 App 或官方 Breezy 安装。

## Installation

从 [Releases](https://github.com/microzjs/Mint-Weather/releases) 下载 APK。包名 `com.mint.weather`，可与官方 Breezy 并存。首次使用时手动添加城市或自行选择定位权限，再从桌面 Android widgets 列表添加“时钟 + 今日（水平排列）”。

## 构建

使用 JDK 21、Gradle Wrapper 9.7.1、Android SDK 37、Build Tools 36.0.0。
在本地 `local.properties` 设置 `sdk.dir`，执行 `./gradlew :app:assembleFreenetDebug`。
不传 `-Pbreezy`，使用本项目品牌配置。当前源码来源为上游 v6.2.2 的发布存档，首个提交保留未修改的基线，后续提交记录本项目修改。

## 隐私

基于原项目的无追踪设计；联网服务仍能接收查询坐标与 IP。定位是可选的，手动城市查询可以不授予定位。Freenet 限制服务源范围，但不等于断网或不向任何服务发送数据。详情见 [隐私说明](PRIVACY.md)。

## 版权与来源

**基于 Breezy Weather 修改。** 原项目及其贡献者保留原有作品的版权；Mint Weather 的修改由 microzjs 于 2026 年完成。继续采用 [GNU LGPL v3](LICENSE)，并保留 [补充许可与商标说明](LICENSE_ADDITIONAL)。图标为 Mint Weather 自有代码绘制。其他依赖及其许可沿用上游声明。

应用“关于”页面同样显示来源与修改说明。上游功能与文档见 [原始 README](docs/UPSTREAM_README.md)。请向本仓库反馈定制版问题，不要把本项目新增问题提交给上游维护者。

## 自动化与通知

本仓库不启用自动 GitHub Actions，也不配置构建或上传失败的邮件发送步骤。构建与发布由维护者手动执行。

