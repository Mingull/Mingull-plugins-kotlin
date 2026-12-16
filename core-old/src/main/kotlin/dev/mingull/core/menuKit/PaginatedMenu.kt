package dev.mingull.core.menuKit

import dev.mingull.core.menuKit.utils.BorderType
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Material

abstract class PaginatedMenu(playerMenuController: PlayerMenuController) : Menu(playerMenuController) {
    private var index = 0
    private val pageSize: Int
    private var totalPages = 0
    private var cachedIcons: List<Icon>? = null

    private var withFirstButton = false
    private var withLastButton = false

    private var firstButton = Button(Icon(Material.ARROW, Component.empty()).setAction { first() }, 47)
    private var prevButton = Button(Icon(Material.ARROW, Component.empty()).setAction { prev() }, 48)
    private var nextButton = Button(Icon(Material.ARROW, Component.empty()).setAction { next() }, 50)
    private var lastButton = Button(Icon(Material.ARROW, Component.empty()).setAction { last() }, 51)

    override val rows: Rows = Rows.SIX

    override val cancelClicks: Boolean = true

    override val icons: Map<Int, Icon>
        get() {
            val items = getData()
            val validSlots = menuBorder.getValidSlots(getInventory())
            val startIndex = index * pageSize

            return items
                .drop(startIndex)
                .take(pageSize)
                .zip(validSlots)
                .associate { (icon, slot) -> slot to icon }
        }

    init {
        menuBorder.setBorder(BorderType.BOTTOM, Icon(Material.BLACK_STAINED_GLASS_PANE), rows)

        menuBorder.setIcon(prevButton.slot, prevButton.icon)
        menuBorder.setIcon(nextButton.slot, nextButton.icon)

        pageSize = (0 until rows.slots).count { it !in menuBorder.borderSlots }

        require(pageSize > 0) { "PaginatedMenu must have at least one usable inventory slot." }
    }

    /**
     * Retrieves the data to be paginated.
     * Caches the data until the menu is reopened.
     */
    fun getData(): List<Icon> {
        val items = cachedIcons ?: populateMenu.toList().also {
            cachedIcons = it
        }

        totalPages = if (items.isEmpty()) {
            0
        } else {
            (items.size + pageSize - 1) / pageSize
        }

        // Keep the current page valid if the data has shrunk.
        index = if (totalPages == 0) {
            0
        } else {
            index.coerceIn(0, totalPages - 1)
        }

        updateNavigationButtons()
        return items
    }

    /**
     * Populates the menu with icons for pagination.
     */
    abstract val populateMenu: List<Icon>

    private fun updateNavigationButtons() {
        firstButton.icon.setDisplayName(
            MiniMessage.miniMessage().deserialize(
                if (isFirst()) "<gray>First Page"
                else "<green>First Page"
            )
        )

        prevButton.icon.setDisplayName(
            MiniMessage.miniMessage().deserialize(
                if (hasPrev()) "<green>Previous Page"
                else "<gray>Previous Page"
            )
        )

        nextButton.icon.setDisplayName(
            MiniMessage.miniMessage().deserialize(
                if (hasNext()) "<green>Next Page"
                else "<gray>Next Page"
            )
        )

        lastButton.icon.setDisplayName(
            MiniMessage.miniMessage().deserialize(
                if (totalPages > 0 && !isLast()) "<green>Last Page"
                else "<gray>Last Page"
            )
        )
    }

    private fun calculatePageSize(): Int = rows.slots - menuBorder.size

    private fun invalidateCache() {
        cachedIcons = null
        totalPages = 0
        index = 0
    }

    private fun changePage(newIndex: Int): Boolean {
        if (newIndex !in 0 until totalPages || newIndex == index) {
            return false
        }

        index = newIndex
        updateNavigationButtons()
        reloadItems()
        return true
    }

    fun first(): Boolean = if (withFirstButton) changePage(0) else false

    fun next(): Boolean = changePage(index + 1)

    fun prev(): Boolean = changePage(index - 1)

    fun last(): Boolean = if (withLastButton) changePage(totalPages - 1) else false

    fun isFirst(): Boolean = index == 0

    fun hasNext(): Boolean = totalPages > 0 && index < totalPages - 1

    fun hasPrev(): Boolean = index > 0

    fun isLast(): Boolean = totalPages > 0 && index == totalPages - 1

    override fun open() {
        invalidateCache()
        getData()
        super.open()
    }

    /**
     * Invalidates cached data and refreshes the menu if it is open.
     */
    fun refresh() {
        invalidateCache()
        getData()

        val player = playerMenuController.owner
        if (player.openInventory.topInventory.holder === this) {
            reloadItems()
        }
    }

    /**
     * Enables the first-page button.
     */
    fun withFirstIcon() {
        withFirstButton = true
        setFirstIcon(firstButton.slot, firstButton.icon)
    }

    fun setFirstIcon(slot: Int, icon: Icon) {
        withFirstButton = true
        firstButton = Button(icon, slot)
        menuBorder.setIcon(slot, icon)
    }

    fun setPrevIcon(slot: Int, icon: Icon) {
        prevButton = Button(icon, slot)
        menuBorder.setIcon(slot, icon)
    }

    fun setNextIcon(slot: Int, icon: Icon) {
        nextButton = Button(icon, slot)
        menuBorder.setIcon(slot, icon)
    }

    /**
     * Enables the last-page button.
     */
    fun withLastIcon() {
        withLastButton = true
        setLastIcon(lastButton.slot, lastButton.icon)
    }

    fun setLastIcon(slot: Int, icon: Icon) {
        withLastButton = true
        lastButton = Button(icon, slot)
        menuBorder.setIcon(slot, icon)
    }

    data class Button(val icon: Icon, val slot: Int)
}