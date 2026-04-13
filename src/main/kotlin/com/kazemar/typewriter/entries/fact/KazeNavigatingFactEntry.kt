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
    "kaze_navigating_fact",
    "检测玩家是否正在使用 KazeRoadGuide 导航",
    Colors.PURPLE,
    "mdi:navigation"
)
/**
 * 检测玩家是否正在使用 KazeRoadGuide 进行导航。
 * 返回 1 表示正在导航, 0 表示未导航。
 *
 * <fields.ReadonlyFactInfo />
 *
 * ## 使用场景
 *
 * 在 NPC 对话中根据玩家是否在导航来切换不同的对话分支。
 * 例如: 如果玩家正在导航, NPC 说 "看起来你正在赶路, 祝旅途愉快!";
 * 否则 NPC 说 "需要我帮你指路吗?"
 */
class KazeNavigatingFactEntry(
    override val id: String = "",
    override val name: String = "",
    override val comment: String = "",
    override val group: Ref<GroupEntry> = emptyRef(),
) : ReadableFactEntry {
    override fun readSinglePlayer(player: Player): FactData {
        val plugin = KazeRoadGuide.getInstance() ?: return FactData(0)
        val isNavigating = plugin.navigationManager.isNavigating(player.uniqueId)
        return FactData(if (isNavigating) 1 else 0)
    }
}
