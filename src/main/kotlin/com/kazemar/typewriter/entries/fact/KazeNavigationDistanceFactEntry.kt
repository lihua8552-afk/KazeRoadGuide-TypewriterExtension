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
    "kaze_navigation_distance_fact",
    "获取玩家当前导航的剩余距离",
    Colors.PURPLE,
    "mdi:map-marker-distance"
)
/**
 * 获取玩家当前导航的剩余距离 (单位: 格/方块)。
 * 如果玩家未在导航中, 返回 0。
 * 返回值为整数 (四舍五入)。
 *
 * <fields.ReadonlyFactInfo />
 *
 * ## 使用场景
 *
 * 根据玩家到目的地的剩余距离触发不同的对话或动作。
 * 例如: 距离小于 50 格时 NPC 说 "你快到了!";
 * 距离大于 200 格时 NPC 说 "路途遥远, 小心旅途中的怪物。"
 */
class KazeNavigationDistanceFactEntry(
    override val id: String = "",
    override val name: String = "",
    override val comment: String = "",
    override val group: Ref<GroupEntry> = emptyRef(),
) : ReadableFactEntry {
    override fun readSinglePlayer(player: Player): FactData {
        val plugin = KazeRoadGuide.getInstance() ?: return FactData(0)
        val session = plugin.navigationManager.getSession(player.uniqueId)
            ?: return FactData(0)
        return FactData(session.remainingDistance.toInt())
    }
}
