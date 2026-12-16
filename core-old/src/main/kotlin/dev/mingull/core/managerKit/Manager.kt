package dev.mingull.core.managerKit

import org.bukkit.plugin.java.JavaPlugin

abstract class Manager(val plugin: JavaPlugin) {
    open fun enable() {}
    open fun disable() {}
}