package nl.mingull.vanillagames

import org.bukkit.plugin.java.JavaPlugin

class Debugger(
    private val plugin: JavaPlugin,
    private val enabled: () -> Boolean
) {
    fun log(message: () -> String) {
        if (!enabled()) return
        plugin.logger.info("[DEBUG] ${message()}")
    }
}