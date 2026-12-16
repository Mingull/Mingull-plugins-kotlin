package nl.mingull.vanillagames

import dev.mingull.core.managerKit.Manager
import dev.mingull.core.menuKit.MenuManager
import java.io.File
import java.util.logging.Logger
import nl.mingull.vanillagames.messages.Messages
import org.bukkit.plugin.java.JavaPlugin

class VanillaGamesPlugin : JavaPlugin() {
    private val messagesConfig = File(dataFolder, "messages.yml")
    private val managers: MutableMap<Int, Manager> = HashMap()
    lateinit var messages: Messages
        private set

    companion object {
        lateinit var instance: VanillaGamesPlugin
            private set
        lateinit var debugger: Debugger
            private set
        val logger: Logger
            get() = instance.logger
    }

    override fun onLoad() {
        // check if resource exists, if not, save the default one
        saveDefaultConfig()
        saveMessageConfig()
    }

    override fun onEnable() {
        instance = this
        debugger = Debugger(this) { this.config.getBoolean("debug", false) }
        this.messages = Messages(messagesConfig)
        MenuManager.create(this)
        logger.info("VanillaGames enabled!")
    }

    override fun onDisable() {
        logger.info("VanillaGames disabled!")
    }

    private fun saveMessageConfig() {
        if (!messagesConfig.exists()) {
            saveResource("messages.yml", false)
        }
    }

    private fun registerManagers(vararg managers: Manager) {
        for (manager in managers) {
            this.managers[manager.hashCode()] = manager
        }
    }

    // public <T extends Manager> T getManager(Class<T> clazz) {
    // 	for (Manager manager : managers.values()) {
    // 		if (clazz.isInstance(manager)) {
    // 			return (T) manager;
    // 		}
    // 	}
    // 	return null;
    // }

    fun <T : Manager> getManager(clazz: Class<T>): T? {
        for (manager in managers.values) {
            if (clazz.isInstance(manager)) {
                return clazz.cast(manager)
            }
        }
        return null
    }
}
