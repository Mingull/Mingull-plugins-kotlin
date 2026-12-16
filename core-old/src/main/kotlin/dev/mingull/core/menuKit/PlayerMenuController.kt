package dev.mingull.core.menuKit

import org.bukkit.entity.Player
import java.util.Stack

class PlayerMenuController(val owner: Player) {
    @PublishedApi
    internal val controllerData = mutableMapOf<String, Any>()
    private val history = Stack<Menu>()

    fun setData(key: String, value: Any) {
        this.controllerData[key] = value
    }

    fun setData(key: Enum<*>, value: Any) {
        this.controllerData[key.toString()] = value
    }

    fun getData(key: String): Any? {
        return this.controllerData[key]
    }

    fun getData(key: Enum<*>): Any? {
        return this.controllerData[key.toString()]
    }

    @JvmName("getTypedData")
    inline fun <reified T> getData(key: String): T? {
        return this.controllerData[key] as? T
    }

    @JvmName("getTypedDataByEnum")
    inline fun <reified T> getData(key: Enum<*>): T? {
        return this.controllerData[key.toString()] as? T
    }

    fun prevMenu(): Menu? {
        if (this.history.isEmpty())
            return null
        return this.history.pop()
    }

    fun pushMenu(menu: Menu) {
        this.history.push(menu)
    }
}