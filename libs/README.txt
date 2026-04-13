请将以下 jar 文件放入此目录:

1. Typewriter 插件 jar (如 Typewriter-0.8.0.jar)
   - 下载地址: https://modrinth.com/plugin/typewriter 或 https://github.com/gabber235/Typewriter/releases
   - 包含 Typewriter 的 core 和 engine-paper 类

2. KazeRoadGuide 插件 jar (如 KazeRoadGuide-1.0.0.jar)
   - 从 KazeRoadGuide-Plugin 项目编译: mvn package
   - 在 target/ 目录下找到 KazeRoadGuide-1.0.0.jar

这些 jar 仅作为编译时依赖 (compileOnly), 不会打包到最终的扩展 jar 中。
