package nl.mingull.vanillagames.menus

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import dev.mingull.core.menuKit.Icon
import dev.mingull.core.menuKit.Menu
import dev.mingull.core.menuKit.PlayerMenuController
import dev.mingull.core.menuKit.Rows
import dev.mingull.core.menuKit.utils.BorderType
import org.bukkit.Material

class TestMenu(playerMenuController: PlayerMenuController) : Menu(playerMenuController) {
    override val title: Component = MiniMessage.miniMessage().deserialize("<green>Test Menu")

    override val rows: Rows = Rows.SIX

    override val cancelClicks: Boolean = true

    override val icons: Map<Int, Icon>
        get() {
            val icons = mutableMapOf<Int, Icon>()
            icons[3] = Icon(
                Material.CHEST,
                MiniMessage.miniMessage().deserialize("<gold>List")
            ).setAction { p -> p.sendMessage(MiniMessage.miniMessage().deserialize("<gold>List clicked")) }
            icons[5] = Icon(
                Material.EMERALD,
                MiniMessage.miniMessage().deserialize("<green>Add")
            ).setAction { p -> p.sendMessage(MiniMessage.miniMessage().deserialize("<green>Add clicked")) }
            return icons
        }

    init {
        menuBorder.setBorder(BorderType.NONE, rows)
    }
}
