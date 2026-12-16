package dev.mingull.core.menuKit

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.InventoryHolder

abstract class Menu(protected val playerMenuController: PlayerMenuController) : InventoryHolder {
    // A map of all the icons placed in the menu, including both regular and border icons
    protected val menuIcons = mutableMapOf<Int, Icon>()
    private val fillerIcons = mutableMapOf<Int, Icon>()

    // The inventory for the menu, initialized when the menu is opened
    protected lateinit var menu: Inventory

    // The player who owns this menu
    protected val owner: Player = playerMenuController.owner

    // The border for the menu
    protected val menuBorder = MenuBorder()

    open fun open() {
        // Recreate the inventory for the menu as it might have changed in size or title since it was last opened
        menu = Bukkit.createInventory(this, rows.slots, title)

        // Set the border items in the inventory
        menuBorder.border.forEach { (slot, icon) ->
            this.menuIcons[slot] = icon
            menu.setItem(slot, icon.item)
        }

        // Set the regular icons in the inventory
        icons.forEach { (slot, icon) ->
            this.menuIcons[slot] = icon
            menu.setItem(slot, icon.item)
        }

        // Open the inventory for the player and push this menu onto the player's menu stack
        owner.openInventory(menu)
        playerMenuController.pushMenu(this)
    }

    fun back() {
        val menu = playerMenuController.prevMenu() ?: return

        MenuManager.openMenu(menu::class.java, playerMenuController.owner)
    }

    fun getIcon(slot: Int): Icon? {
        return this.menuIcons[slot]
    }

    fun click(slot: Int, player: Player) {
        val icon = this.menuIcons[slot] ?: return

        icon.click(player)
    }

    fun click(slot: Int, player: Player, event: InventoryClickEvent) {
        val icon = this.menuIcons[slot] ?: return

        icon.click(player, event)
    }

    override fun getInventory(): Inventory = menu

    /**
     * The title of the menu. Defaults to "Menu"
     */
    open val title: Component = MiniMessage.miniMessage().deserialize("Menu")

    /**
     * The number of rows in the menu. Defaults to six rows.
     */
    open val rows: Rows = Rows.SIX

    /**
     * Whether clicks in the menu should be cancelled. Defaults to true.
     */
    open val cancelClicks: Boolean = true

    /**
     * @return the icons of the menu
     */
    abstract val icons: Map<Int, Icon>

    /**
     * Called when the menu is closed.
     */
    open fun onClose() {}

    protected fun reloadItems() {
        menu.clear()
        menuIcons.clear()

        menuBorder.border.forEach { (slot, icon) ->
            menuIcons[slot] = icon
            menu.setItem(slot, icon.item.clone())
        }

        fillerIcons.forEach { (slot, icon) ->
            if (slot !in menuIcons) {
                menuIcons[slot] = icon
                menu.setItem(slot, icon.item.clone())
            }
        }

        icons.forEach { (slot, icon) ->
            menuIcons[slot] = icon
            menu.setItem(slot, icon.item.clone())
        }
    }

    fun reload() {
        owner.closeInventory()
        MenuManager.openMenu(this::class.java, owner)
    }

    fun setFiller(icon: Icon) {
        for (slot in 0 until menu.size) {
            if (slot !in menuIcons) {
                fillerIcons[slot] = icon
                menuIcons[slot] = icon
            }
        }
    }

    fun setBackIcon() = setBackIcon(0)

    fun setBackIcon(slot: Int) =
        setBackIcon(slot, Icon(Material.BARRIER, MiniMessage.miniMessage().deserialize("<blue>Back")))


    fun setBackIcon(slot: Int, icon: Icon) {
        icon.setAction { back() }

        val button = Button(icon, slot)
        menuBorder.setIcon(button.slot, button.icon)
    }

    data class Button(val icon: Icon, val slot: Int)
}