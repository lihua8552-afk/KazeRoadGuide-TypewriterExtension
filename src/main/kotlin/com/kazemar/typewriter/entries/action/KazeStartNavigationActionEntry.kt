package com.kazemar.typewriter.entries.action

import com.kazemar.kazeroadguide.KazeRoadGuide
import com.kazemar.kazeroadguide.event.NavigationStopEvent
import com.kazemar.kazeroadguide.model.POI
import com.kazemar.kazeroadguide.model.Road
import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.extension.annotations.Entry
import com.typewritermc.core.extension.annotations.Help
import com.typewritermc.engine.paper.entry.Criteria
import com.typewritermc.engine.paper.entry.Modifier
import com.typewritermc.engine.paper.entry.TriggerableEntry
import com.typewritermc.engine.paper.entry.entries.ActionEntry
import com.typewritermc.engine.paper.entry.entries.ActionTrigger
import org.bukkit.Bukkit
import org.bukkit.Location

@Entry(
    "kaze_start_navigation",
    "启动 KazeRoadGuide 道路导航",
    Colors.RED,
    "mdi:navigation-variant"
)
class KazeStartNavigationActionEntry(
    override val id: String = "",
    override val name: String = "",
    override val criteria: List<Criteria> = emptyList(),
    override val modifiers: List<Modifier> = emptyList(),
    override val triggers: List<Ref<TriggerableEntry>> = emptyList(),
    @Help("目标名称：道路 ID/名称、POI ID/名称，或坐标字符串")
    val target: String = "",
    @Help("目标类型：road、poi、coord，或 auto（按 road -> poi -> coord 自动判断）")
    val targetType: String = "road",
) : ActionEntry {

    override fun ActionTrigger.execute() {
        val plugin = KazeRoadGuide.getInstance() ?: return
        val resolved = resolveTarget(plugin, target, targetType, player.location) ?: return

        if (plugin.navigationManager.isNavigating(player.uniqueId)) {
            plugin.navigationManager.stopNavigation(player.uniqueId, NavigationStopEvent.StopReason.EXTERNAL)
        }

        plugin.navigationManager.startNavigation(player, resolved.destination)
    }

    private fun resolveTarget(
        plugin: KazeRoadGuide,
        target: String,
        targetType: String,
        playerLocation: Location,
    ): ResolvedTarget? {
        return when (targetType.lowercase()) {
            "road" -> resolveRoad(plugin, target)
            "poi" -> resolvePoi(plugin, target)
            "coord" -> resolveCoordinate(target, playerLocation)
            "auto" -> resolveRoad(plugin, target)
                ?: resolvePoi(plugin, target)
                ?: resolveCoordinate(target, playerLocation)
            else -> null
        }
    }

    private fun resolveRoad(plugin: KazeRoadGuide, target: String): ResolvedTarget? {
        val road: Road = plugin.roadManager.getRoad(target) ?: return null
        val nodes = road.nodes
        if (nodes.isEmpty()) {
            return null
        }

        val destination = nodes.last().toLocation() ?: return null
        return ResolvedTarget(destination)
    }

    private fun resolvePoi(plugin: KazeRoadGuide, target: String): ResolvedTarget? {
        val poi: POI = plugin.poiManager.getPOI(target) ?: return null
        val destination = poi.toLocation() ?: return null
        return ResolvedTarget(destination)
    }

    private fun resolveCoordinate(target: String, playerLocation: Location): ResolvedTarget? {
        val parts = target.split(",")
        return try {
            when (parts.size) {
                3 -> {
                    val world = playerLocation.world ?: return null
                    ResolvedTarget(
                        Location(
                            world,
                            parts[0].trim().toDouble(),
                            parts[1].trim().toDouble(),
                            parts[2].trim().toDouble(),
                        ),
                    )
                }

                4 -> {
                    val world = Bukkit.getWorld(parts[0].trim()) ?: return null
                    ResolvedTarget(
                        Location(
                            world,
                            parts[1].trim().toDouble(),
                            parts[2].trim().toDouble(),
                            parts[3].trim().toDouble(),
                        ),
                    )
                }

                else -> null
            }
        } catch (_: NumberFormatException) {
            null
        }
    }

    private data class ResolvedTarget(
        val destination: Location,
    )
}
