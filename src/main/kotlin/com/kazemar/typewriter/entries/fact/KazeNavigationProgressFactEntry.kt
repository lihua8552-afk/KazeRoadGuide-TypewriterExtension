package com.kazemar.typewriter.entries.fact

import com.kazemar.kazeroadguide.KazeRoadGuide
import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.entries.emptyRef
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.core.extension.annotations.Help
import com.typewritermc.engine.paper.entry.entries.GroupEntry
import com.typewritermc.engine.paper.entry.entries.ReadableFactEntry
import com.typewritermc.engine.paper.facts.FactData
import org.bukkit.entity.Player

@Entry(
    "kaze_navigation_progress_fact",
    "获取玩家当前导航的完成进度百分比",
    Colors.PURPLE,
    "mdi:progress-check"
)
/**
 * 获取玩家当前导航的完成进度百分比 (0~100)。
 * 如果玩家未在导航中, 返回 0。
 *
 * <fields.ReadonlyFactInfo />
 *
 * ## 使用场景
 *
 * 在任务流程中根据导航进度触发阶段性事件。
 * 例如: 当进度达到 50% 时触发中途剧情或遭遇战;
 * 当进度达到 90% 时 NPC 发送鼓励消息。
 */
class KazeNavigationProgressFactEntry(
    override val id: String = "",
    override val name: String = "",
    override val comment: String = "",
    override val group: Ref<GroupEntry> = emptyRef(),
) : ReadableFactEntry {
    override fun readSinglePlayer(player: Player): FactData {
        val plugin = KazeRoadGuide.getInstance() ?: return FactData(0)
        val session = plugin.navigationManager.getSession(player.uniqueId)
            ?: return FactData(0)
        val total = session.totalDistance
        if (total <= 0) return FactData(100)
        val remaining = session.remainingDistance
        val progress = ((1.0 - remaining / total) * 100).toInt().coerceIn(0, 100)
        return FactData(progress)
    }
}
