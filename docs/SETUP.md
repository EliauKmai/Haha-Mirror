# 环境与运行说明

## 依赖

- **JDK 8**（建议与 JMF 位数一致，常见为 32 位 Windows 环境）
- **JMF（Java Media Framework）**：安装后将 `lib` 下的 jar、zip 加入 IDE / 编译 classpath
- **摄像头**：Windows 下使用 VFW 设备字符串（见 `Main.java` 中 `str`）；若画面异常可尝试虚拟摄像头（如说明中提到的 VCam）

## IntelliJ IDEA

1. 打开本仓库根目录（含 `pom.xml` 的目录）。
2. **File → Project Structure → Libraries**：添加 JMF 安装目录 `lib` 下全部 jar/zip。
3. 运行 `hahamirror.Main` 的 `main` 方法。

## Maven 说明

`pom.xml` 仅用于统一源码目录与 Java 8 编译设置；**JMF 不在 Maven Central 中**，需按上文手动添加依赖库后才能完整编译、运行。

## 配置文件

程序会将截图/视频目录与格式保存在用户目录下：

`%USERPROFILE%\.hahamirror\settings.dat`

若曾使用旧版写入 `D:\data.txt`，首次启动仍会尝试读取该文件作为迁移。

---

以下为原作者免责声明与联系方式（摘自原 `说明.txt`）：

本项目为个人用途开发，不涉及任何商业用途。用户在使用过程中应遵守相关法律法规，不得将本项目用于非法活动。

由于本项目不提供技术支持和维护服务，用户在使用过程中遇到任何技术问题，需自行解决或寻求第三方专业技术支持。

本项目按「现状」提供，项目开发者不提供任何形式的明示或暗示保证；不对因使用本项目引起的损害负责。

联系（原作者）：V Covecoc · Email covecoc@henu.edu.cn
