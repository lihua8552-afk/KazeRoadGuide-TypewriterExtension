package com.kazemar.typewriter.entries.event

import com.kazemar.kazeroadguide.event.NavigationStopEvent
import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Query
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.core.extension.annotations.EntryListener
import com.typewritermc.core.interaction.context
import com.typewritermc.engine.paper.entry.TriggerableEntry
import com.typewritermc.engine.paper.entry.entries.EventEntry
import com.typewritermc.engine.paper.entry.triggerAllFor

@Entry(
    "kaze_navigation_stop_event",
    "当玩家导航被停止时触发",
    Colors.YELLOW,
    "mdi:stop-circle"
)
/**
 * 当玩家的 KazeRoadGuide 导航被停止时触发此事件。
 * 包括玩家手动停止、断开连接或被外部系统取消。
 *
 * ## 使用场景
 *
 * 当玩家放弃导航时, 记录任务失败或触发相应的对话。
 * 可以用于在护送任务中检测玩家是否中途放弃。
 */
class KazeNavigationStopEventEntry(
    override val id: String = "",
    override val name: String = "",
    override val triggers: List<Ref<TriggerableEntry>> = emptyList(),
) : EventEntry

@EntryListener(KazeNavigationStopEventEntry::class)
fun onNavigationStop(event: NavigationStopEvent, query: Query<KazeNavigationStopEventEntry>) {
    query.find().triggerAllFor(event.player, context())
}
