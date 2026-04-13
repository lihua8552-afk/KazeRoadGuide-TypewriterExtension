# KazeRoadGuide Typewriter Extension

KazeRoadGuide 的 Typewriter 扩展，用来把道路导航能力接入 Typewriter 的 Facts、Actions 和 Events。

## 这是什么

安装后，你可以直接在 Typewriter Web 编辑器里：

- 读取玩家当前是否在导航、剩余距离、导航进度
- 触发开始导航或停止导航
- 监听导航开始、到达、停止事件

适合做 NPC 引路、任务护送、分支对话和到达奖励。

## 前置要求

- Java 21
- Paper 1.21.x
- KazeRoadGuide 主插件
- Typewriter `0.9.0-beta-171`
- PlaceholderAPI

## 安装

1. 将 `KazeRoadGuide-1.0.0.jar` 放入服务器 `plugins/`
2. 将扩展 jar 放入 `plugins/Typewriter/extensions/`
3. 重启服务器

## 提供的入口

### Facts

- `kaze_navigating_fact`
- `kaze_navigation_distance_fact`
- `kaze_navigation_progress_fact`
- `kaze_road_count_fact`

### Actions

- `kaze_start_navigation`
- `kaze_stop_navigation`

### Events

- `kaze_navigation_start_event`
- `kaze_navigation_arrive_event`
- `kaze_navigation_stop_event`

## 快速示例

### 让 NPC 帮玩家开路

在 Typewriter 中添加 `kaze_start_navigation`：

- `target = "east_market"`
- `targetType = "poi"`

或使用道路：

- `target = "market_road"`
- `targetType = "road"`

也支持坐标：

- `target = "100,64,200"`
- `targetType = "coord"`

### 到达后发奖励

监听 `kaze_navigation_arrive_event`，然后串接后续对话、奖励或任务状态修改。

## 与主插件的联动

KazeRoadGuide 主插件还提供 PlaceholderAPI 占位符，例如：

- `%kazeroadguide_navigating%`
- `%kazeroadguide_distance%`
- `%kazeroadguide_progress%`
- `%kazeroadguide_destination%`

另外，主插件的 `config.yml` 支持通过 Typewriter 的占位符值自动触发导航：

```yaml
typewriter:
  enabled: true
  check-interval: 20
  conditions:
    - placeholder: "%typewriter_navigate_market%"
      value: "1"
      target: "market_road"
      type: road
```

## 构建

先按 `libs/README.txt` 准备依赖 jar，再执行：

```bash
gradlew.bat shadowJar
```

产物位置：

```text
build/libs/KazeRoadGuideExtension-1.0.0.jar
```

## 额外文档

- 完整示例：`NPC任务+道路导航教程.txt`
- 扩展描述：`src/main/resources/extension.json`

## 作者

AiannoToke
