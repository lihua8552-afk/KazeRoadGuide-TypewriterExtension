package com.kazemar.typewriter.entries.action

import com.kazemar.kazeroadguide.KazeRoadGuide
import com.kazemar.kazeroadguide.event.NavigationStopEvent
import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.engine.paper.entry.Criteria
import com.typewritermc.engine.paper.entry.Modifier
import com.typewritermc.engine.paper.entry.TriggerableEntry
import com.typewritermc.engine.paper.entry.entries.ActionEntry
import com.typewritermc.engine.paper.entry.entries.ActionTrigger

@Entry(
    "kaze_stop_navigation",
    "停止玩家当前的 KazeRoadGuide 导航",
    Colors.RED,
    "mdi:navigation-variant-off"
)
class KazeStopNavigationActionEntry(
    override val id: String = "",
    override val name: String = "",
    override val criteria: List<Criteria> = emptyList(),
    override val modifiers: List<Modifier> = emptyList(),
    override val triggers: List<Ref<TriggerableEntry>> = emptyList(),
) : ActionEntry {
    override fun ActionTrigger.execute() {
        val plugin = KazeRoadGuide.getInstance() ?: return
        if (plugin.navigationManager.isNavigating(player.uniqueId)) {
            plugin.navigationManager.stopNavigation(player.uniqueId, NavigationStopEvent.StopReason.EXTERNAL)
        }
    }
}
