package dev.mingull.core.utils

import org.bukkit.Bukkit
import org.bukkit.Location

object LocationUtils {
    fun serialize(location: Location): String = "${location.world.name},${location.x},${location.y},${location.z},"

    fun deserialize(serialized: String): Location? {
        val parts = serialized.split(",")
        if (parts.size != 4) return null

        val world = Bukkit.getWorld(parts[0]) ?: return null

        try {
            val x = parts[1].toDouble()
            val y = parts[2].toDouble()
            val z = parts[3].toDouble()
            return Location(world, x, y, z)
        } catch (e: NumberFormatException) {
            return null
        }
    }
}