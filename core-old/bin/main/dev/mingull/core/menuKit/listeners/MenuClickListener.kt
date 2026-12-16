package dev.mingull.core.menuKit.listeners

import dev.mingull.core.menuKit.Menu
import dev.mingull.core.menuKit.MenuManager
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.event.player.PlayerQuitEvent

class MenuClickListener : Listener {
    @EventHandler
    fun onMenuClick(event: InventoryClickEvent) {
        val inventory = event.clickedInventory ?: return
        if (inventory.holder !is Menu) return

        if (inventory.getItem(event.slot) == null) {
            return
        }

        val menu = inventory.holder as Menu
        if (menu.cancelClicks) {
            event.isCancelled = true
        }

        val player = event.whoClicked as Player

        val icon = menu.getIcon(event.slot) ?: return
        if (icon.eventAction != null) {
            menu.click(event.slot, player, event)
        } else {
            menu.click(event.slot, player)
        }
    }

    @EventHandler
    fun onMenuClose(event: InventoryClickEvent) {
        val holder = event.clickedInventory?.holder ?: return
        if (holder !is Menu) return

        holder.onClose()
    }

    @EventHandler
    fun onPlayerLeave(event: PlayerQuitEvent) {
        try {
            val player = event.player
            MenuManager.removePlayerMenuController(player)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}