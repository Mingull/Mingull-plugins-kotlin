package dev.mingull.core.menuKit

import dev.mingull.core.menuKit.utils.BorderType
import org.bukkit.Material
import org.bukkit.inventory.Inventory

class MenuBorder {
    private val icons = mutableMapOf<Int, Icon>()
    private var type: BorderType = BorderType.NONE
    private var icon: Icon = DEFAULT_ICON

    companion object {
        val DEFAULT_ICON: Icon = Icon(Material.AIR)
    }

    constructor(type: BorderType = BorderType.NONE, icon: Icon = DEFAULT_ICON, rows: Rows = Rows.ONE) {
        this.type = type
        this.icon = icon
        createBorder(rows)
    }

    fun setBorder(type: BorderType = BorderType.NONE, rows: Rows) {
        setBorder(type, DEFAULT_ICON, rows, false)
    }

    fun setBorder(type: BorderType, icon: Icon, rows: Rows) {
        setBorder(type, icon, rows, false)
    }

    fun setBorder(type: BorderType, icon: Icon, rows: Rows, cancelClicks: Boolean) {
        this.type = type
        this.icon = icon
        this.icon.setAction { p, e ->
            e.isCancelled = cancelClicks
        }
        createBorder(rows)
    }

    // Sets the border of the menu
    private fun createBorder(rows: Rows): Boolean {
        when (type) {
            BorderType.FULL -> setFullBorder(rows)
            BorderType.TOP -> setBorderTop(rows)
            BorderType.BOTTOM -> setBorderBottom(rows)
            BorderType.TOP_BOTTOM -> {
                setBorderTop(rows)
                setBorderBottom(rows)
            }

            BorderType.LEFT -> setBorderLeft(rows)
            BorderType.RIGHT -> setBorderRight(rows)
            BorderType.LEFT_RIGHT -> {
                setBorderLeft(rows)
                setBorderRight(rows)
            }

            BorderType.NONE -> {
            }
        }

        return true
    }

    val border: Map<Int, Icon> = icons

    val borderSlots: Set<Int>
        get() = icons.keys

    /**
     * Gets the valid inventory slots where items can be placed.
     *
     * @return List of non-border slots.
     */
    fun getValidSlots(inv: Inventory): List<Int> {
        val slots = mutableListOf<Int>()
        for (slot in 0 until inv.size) {
            if (!borderSlots.contains(slot)) {
                slots.add(slot)
            }
        }
        return slots
    }

    /**
     * @return The size of the border.
     */
    val size: Int
        get() = icons.size

    /**
     * Set custom icon on the border.
     *
     * @param slot The slot to place the icon. Must be on the border.
     * @param icon The icon to place.
     */
    fun setIcon(slot: Int, icon: Icon) {
        try {
            if (borderSlots.isNotEmpty() && !borderSlots.contains(slot)) {
                throw MenuBorderException("Icon must be placed on the border.")
            }
        } catch (e: MenuBorderException) {
            e.printStackTrace()
        }
        icons[slot] = icon
    }

    private fun setFullBorder(rows: Rows) {
        for (i in 0 until rows.slots) {
            if (i < 9 || i % 9 == 0 || i % 9 == 8 || i > rows.slots - 9) {
                icons.putIfAbsent(i, icon)
            }
        }
    }

    private fun setBorderTop(rows: Rows) {
        for (i in 0 until 9) {
            icons.putIfAbsent(i, icon)
        }
    }

    private fun setBorderBottom(rows: Rows) {
        val size = rows.slots
        for (i in size - 9 until size) {
            icons.putIfAbsent(i, icon)
        }
    }

    private fun setBorderLeft(rows: Rows) {
        for (i in 0 until rows.slots step 9) {
            icons.putIfAbsent(i, icon)
        }
    }

    private fun setBorderRight(rows: Rows) {
        for (i in 8 until rows.slots step 9) {
            icons.putIfAbsent(i, icon)
        }
    }

    class MenuBorderException(message: String) : Exception("[MenuBorder] $message")
}