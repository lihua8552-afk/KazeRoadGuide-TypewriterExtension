package com.kazemar.typewriter.entries.event

import com.kazemar.kazeroadguide.event.NavigationStartEvent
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
    "kaze_navigation_start_event",
    "当玩家开始 KazeRoadGuide 导航时触发",
    Colors.YELLOW,
    "mdi:play-circle"
)
/**
 * 当玩家开始 KazeRoadGuide 道路导航时触发此事件。
 *
 * ## 使用场景
 *
 * 当玩家开始导航时, 触发 NPC 发送祝福消息或启动护送任务。
 * 也可以用于记录玩家的导航行为, 作为任务进度的一部分。
 */
class KazeNavigationStartEventEntry(
    override val id: String = "",
    override val name: String = "",
    override val triggers: List<Ref<TriggerableEntry>> = emptyList(),
) : EventEntry

@EntryListener(KazeNavigationStartEventEntry::class)
fun onNavigationStart(event: NavigationStartEvent, query: Query<KazeNavigationStartEventEntry>) {
    query.find().triggerAllFor(event.player, context())
}
