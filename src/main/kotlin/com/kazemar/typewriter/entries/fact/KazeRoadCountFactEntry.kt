package com.kazemar.typewriter.entries.fact

import com.kazemar.kazeroadguide.KazeRoadGuide
import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.entries.emptyRef
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.engine.paper.entry.entries.GroupEntry
import com.typewritermc.engine.paper.entry.entries.ReadableFactEntry
import com.typewritermc.engine.paper.facts.FactData
import org.bukkit.entity.Player

@Entry(
    "kaze_road_count_fact",
    "获取服务器中道路的总数量",
    Colors.PURPLE,
    "mdi:road-variant"
)
/**
 * 获取服务器中 KazeRoadGuide 道路的总数量。
 *
 * <fields.ReadonlyFactInfo />
 *
 * ## 使用场景
 *
 * 在任务系统中判断道路数量, 用于触发特定剧情。
 * 例如: 当道路数量达到一定数量时, 解锁新的NPC对话。
 */
class KazeRoadCountFactEntry(
    override val id: String = "",
    override val name: String = "",
    override val comment: String = "",
    override val group: Ref<GroupEntry> = emptyRef(),
) : ReadableFactEntry {
    override fun readSinglePlayer(player: Player): FactData {
        val plugin = KazeRoadGuide.getInstance() ?: return FactData(0)
        return FactData(plugin.roadManager.roadCount)
    }
}
