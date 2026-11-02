package nl.mingull.vanillagames.menus

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import nl.mingull.core.menuKit.Icon
import nl.mingull.core.menuKit.PaginatedMenu
import nl.mingull.core.menuKit.PlayerMenuController
import nl.mingull.core.menuKit.utils.BorderType
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.inventory.meta.SkullMeta
import java.net.MalformedURLException
import java.net.URI
import java.util.UUID

class TestPagination(playerMenuController: PlayerMenuController) : PaginatedMenu(playerMenuController) {
    init {
        menuBorder.setBorder(BorderType.NONE, rows)
        // setBackIcon(45)
        // withFirstIcon()
        // withLastIcon()
    }

    override val title: Component =
        MiniMessage.miniMessage().deserialize("<gradient:red:blue>Test Pagination</gradient>")

    override val populateMenu: List<Icon>
        get() {
            val icons = mutableListOf<Icon>()
            Bukkit.getOnlinePlayers().forEach {
                val head = Icon(Material.PLAYER_HEAD)
                head.setDisplayName(MiniMessage.miniMessage().deserialize("<red>${it.name}"))
                head.addLore(MiniMessage.miniMessage().deserialize("<gray>Manage this player"))
                head.addMetadata(SkullMeta::class.java) { meta ->
                    meta.owningPlayer = it
                }
                icons.add(head)
            }
            return icons
        }
}