package com.kazemar.typewriter.entries.event

import com.kazemar.kazeroadguide.event.NavigationArriveEvent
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
    "kaze_navigation_arrive_event",
    "当玩家导航到达目的地时触发",
    Colors.YELLOW,
    "mdi:flag-checkered"
)
/**
 * 当玩家通过 KazeRoadGuide 导航到达目的地时触发此事件。
 *
 * ## 使用场景
 *
 * 当玩家到达目的地时, 触发任务完成对话、奖励发放或下一阶段任务。
 * 可以用于护送任务的完成判定, 或引导新手到达特定地点后解锁功能。
 */
class KazeNavigationArriveEventEntry(
    override val id: String = "",
    override val name: String = "",
    override val triggers: List<Ref<TriggerableEntry>> = emptyList(),
) : EventEntry

@EntryListener(KazeNavigationArriveEventEntry::class)
fun onNavigationArrive(event: NavigationArriveEvent, query: Query<KazeNavigationArriveEventEntry>) {
    query.find().triggerAllFor(event.player, context())
}
