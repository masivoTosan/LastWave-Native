# 第三方声明与来源

本 Fork 基于 https://github.com/Clash-Projects/LastWave-Native 修改，由 masivoTosan 用于简体中文适配和个人测试。原作者与各第三方作者保留其版权；本文件不替代任何原始许可证或 NOTICE。
APK 构建源码：4f12f2160ed65bc9b7f69e2c48a0a35e44dda80b；修改及构建日期：2026-11-30。
主项目继续按仓库 LICENSE（GNU GPLv3）分发。原项目说明与致谢见上游 README。

| 组件 | 构建引用/源码版本 | 来源 |
| --- | --- | --- |
| NewPipeExtractor | v0.26.5 | https://github.com/TeamNewPipe/NewPipeExtractor/tree/v0.26.5 |
| InnerTubeX | v0.11.2 | https://github.com/MetrolistGroup/innertubex/tree/v0.11.2 |
| Jellyfin Media3 FFmpeg decoder | 1.9.0+1 | https://github.com/jellyfin/jellyfin-androidx-media/tree/v1.9.0%2B1 |
| FFmpeg（上述解码器子模块） | 37c90f55d8b6c3948c79449b04755527b4ae1351 | https://github.com/FFmpeg/FFmpeg/tree/37c90f55d8b6c3948c79449b04755527b4ae1351 |
| AndroidX Media（上述解码器子模块） | 7cc1056f840ce226598d3b990d4a6f7cd17e2831 | https://github.com/androidx/media/tree/7cc1056f840ce226598d3b990d4a6f7cd17e2831 |
| libsoxr | 0.1.3 | https://github.com/chirlu/soxr/tree/0.1.3 |
| Oboe | 1.10.0 | https://github.com/google/oboe/tree/1.10.0 |
| Decent USB Audio Driver | 随应用源码提供 | audio/decent-usb-audio-driver/LICENSE |

发布附件 ThirdPartySources.zip 包含上述主要外部组件源码及提取的原始许可文件。
DependencyMetadata.zip 包含实际 debugRuntimeClasspath 的依赖坐标、POM、可取得的源码 JAR 和许可声明；未能取得的项目记录于 UNAVAILABLE.txt。
完整应用源码和仓库内原生代码另以源码 ZIP 提供；标准版独立包名的调整步骤保留在 .github/workflows/zh-debug.yml。
本 Fork 与 Google、YouTube、YouTube Music、Spotify 等服务的运营方无关联，也未获得其背书；相关名称与商标属于各自权利人。
