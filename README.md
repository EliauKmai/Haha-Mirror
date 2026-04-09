# 哈哈镜 (Haha Mirror)

基于 **Java Swing** 与 **JMF（Java Media Framework）** 的桌面程序：从摄像头采集画面，左侧显示原始视频，右侧显示「哈哈镜」实时变形效果，并支持截图与视频录制。

### 在 GitHub 上创建仓库时（可复制）

| 项目 | 建议内容 |
|------|----------|
| **Repository name** | `haha-mirror` |
| **Description（英文）** | Real-time webcam funhouse mirror effects in Java (Swing + JMF): original vs transformed preview, screenshots, and recording. |
| **Description（中文，可选）** | Java 桌面哈哈镜：摄像头实时几何变形、截图与录制（Swing + JMF）。 |
| **Topics** | `java`, `swing`, `jmf`, `webcam`, `funhouse-mirror`, `desktop`, `image-processing` |

备选仓库名：`hahamirror` · `funhouse-mirror-jmf`（更强调技术栈）。

## 功能概览

- 摄像头捕获、暂停 / 继续
- 多种像素级变形特效（纵向拉长、中心内凹、中轴外凸、复合、鬼影、并发中轴外凸等）
- 截图（bmp / png / jpg / gif）
- 录制（依赖 JMF 与所选编码，常见为 AVI 相关配置）
- 保存目录与格式配置（见 [环境与运行](docs/SETUP.md)）

## 仓库结构

```
.
├── LICENSE
├── README.md
├── pom.xml                 # Maven：源码目录与 Java 8；JMF 需手动加入 classpath
├── docs/
│   └── SETUP.md            # 环境、IDE、配置文件说明
└── src/main/java/hahamirror/
    ├── Main.java           # 入口与界面
    ├── E1.java … E6.java   # JMF Effect 特效
    ├── Task.java           # Fork/Join 辅助（E6）
    ├── Set.java            # 设置序列化
    └── CircleButton.java   # 录制窗口圆形按钮
```

## 快速开始

请先阅读 **[docs/SETUP.md](docs/SETUP.md)**：安装 JDK 8、配置 JMF、在 IntelliJ 中添加 JMF 库后再运行 `hahamirror.Main`。

## 许可与声明

本仓库以 **[MIT License](LICENSE)** 授权。使用、修改与分发请同时遵守当地法律法规。

原作者免责声明与联系方式见 [docs/SETUP.md](docs/SETUP.md)。
