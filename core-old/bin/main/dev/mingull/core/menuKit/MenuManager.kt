package dev.mingull.core.menuKit

import dev.mingull.core.managerKit.Manager
import dev.mingull.core.menuKit.exceptions.MenuManagerException
import dev.mingull.core.menuKit.exceptions.MenuManagerNotCreatedException
import dev.mingull.core.menuKit.listeners.MenuClickListener
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.plugin.Plugin
import org.bukkit.plugin.java.JavaPlugin
import java.lang.reflect.InvocationTargetException

class MenuManager(plugin: JavaPlugin) : Manager(plugin) {
    companion object {
        val controllers = mutableMapOf<Player, PlayerMenuController>()
        var isCreated = false

        fun registerListener(plugin: Plugin) {
            var isAlreadyRegistered = false
            for (listener in InventoryClickEvent.getHandlerList().registeredListeners) {
                if (listener.listener is MenuClickListener) {
                    isAlreadyRegistered = true
                    break
                }
            }

            if (!isAlreadyRegistered) {
                plugin.server.pluginManager.registerEvents(MenuClickListener(), plugin)
            }
        }

        /**
         * Creates the MenuManager
         *
         * @param plugin The plugin that is creating the MenuManager
         */
        fun create(plugin: Plugin) {
            plugin.logger.info("Creating MenuManager")

            registerListener(plugin)
            isCreated = true

            plugin.logger.info("MenuManager created")
        }

        /**
         * Open a menu for a player
         *
         * @param menu   The menu class to open
         * @param player The player to open the menu for
         * @throws MenuManagerException
         * @throws MenuManagerNotCreatedException
         */
        fun openMenu(menu: Class<out Menu>, player: Player) {
            try {
                menu.getConstructor(PlayerMenuController::class.java)
                    .newInstance(getPlayerMenuController(player)).open()
            } catch (e: InstantiationException) {
                throw MenuManagerException("Failed to instantiate menu class", e)
            } catch (e: IllegalAccessException) {
                throw MenuManagerException(
                    "Illegal access while trying to instantiate menu class",
                    e
                )
            } catch (e: InvocationTargetException) {
                throw MenuManagerException(
                    "An error occurred while trying to invoke the menu class constructor", e
                )
            } catch (e: NoSuchMethodException) {
                throw MenuManagerException("The menu class constructor could not be found", e)
            }
        }

        /**
         * Get the PlayerMenuController for a player
         *
         * @param player The player to get the controller for
         * @return The controller for the player
         * @throws MenuManagerNotCreatedException
         */
        fun getPlayerMenuController(player: Player): PlayerMenuController? {
            if (!isCreated) {
                throw MenuManagerNotCreatedException()
            }

            if (!(controllers.containsKey(player))) {
                val pmc = PlayerMenuController(player)
                controllers[player] = pmc

                return pmc
            } else {
                return controllers[player]
            }
        }

        /**
         * Remove the PlayerMenuController for a player
         *
         * @param player The player to remove the controller for
         * @throws MenuManagerNotCreatedException
         */
        fun removePlayerMenuController(player: Player) {
            val pmc = getPlayerMenuController(player) ?: return
            controllers.remove(pmc.owner)
        }
    }
}