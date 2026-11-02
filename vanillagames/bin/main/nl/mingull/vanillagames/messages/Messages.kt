package nl.mingull.vanillagames.messages

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver
import nl.mingull.vanillagames.VanillaGamesPlugin
import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import java.io.File

class Messages(private val file: File) {
    private val mm = MiniMessage.miniMessage()
    var config: FileConfiguration
        private set
    var prefix: Component =
        mm.deserialize("<click:suggest_command:/vanillagames><dark_gray>[</dark_gray><gradient:#7F00FF:#00E5FF><b><hover:show_text:'<color:#7F00FF><b>Mingull\\'s</b></color> VanillaGames'>M.</hover><hover:show_text:'Mingull\\'s <color:#7F00FF><b>VanillaGames</b></color>'>A.</hover><hover:show_text:'Mingull\\'s VanillaGames <color:#7F00FF><b>Command</b></color> Executor'>C.</hover><hover:show_text:'Mingull\\'s VanillaGames Command <color:#7F00FF><b>Executor</b></color>'>E.</hover></b></gradient><dark_gray>]</dark_gray></click><reset>")
            .appendSpace()
        private set
    private val notFound = prefixed(Component.text("Message not found"))

    init {
        // Ensure the parent directory exists
        val parent = file.parentFile
        if (parent != null && !parent.exists()) {
            parent.mkdirs()
        }

        // Ensure the messages file exists
        if (!file.exists()) {
            try {
                file.createNewFile()
            } catch (e: Exception) {
                throw RuntimeException("Failed to create messages.yml", e)
            }
        }
        this.config = YamlConfiguration.loadConfiguration(file)
        this.config.options().setHeader(
            listOf(
                "===========================================================================",
                "                      VanillaGames :: Messages",
                "",
                "         Player-visible messages for the VanillaGames plugin.",
                "                 MiniMessage formatting is supported.",
                "",
                "  Changes require the plugin to be reloaded or the server to be restarted.",
                "============================================================================"
            )
        )

        try {
            this.config.save(file)
        } catch (e: Exception) {
            throw RuntimeException("Failed to load messages.yml", e)
        }
    }

    fun getMessage(type: MessageType): Component =
        getMessage(type, TagResolver.empty())

    fun getMessage(type: MessageType, vararg resolvers: TagResolver): Component {
        if (type.isList) {
            val messages = this.config.getStringList(type.path)
            if (messages.isEmpty()) {
                VanillaGamesPlugin.logger.warning("Missing message key: ${type.path}")
                return notFound
            }

            val combined = StringBuilder()

            messages.forEach {
                combined.append(it).append("\n")
            }

            combined.setLength(combined.length - 1) // remove last newline

            return mm.deserialize(combined.toString(), TagResolver.resolver(*resolvers))
        } else {
            val messageString = this.config.getString(type.path)
            if (messageString == null) {
                VanillaGamesPlugin.logger.warning("Missing message key: ${type.path}")
                return notFound
            }

            return mm.deserialize(messageString, TagResolver.resolver(*resolvers))
        }
    }

    fun getPrefixedMessage(type: MessageType): Component =
        getPrefixedMessage(type, TagResolver.empty())

    fun getPrefixedMessage(type: MessageType, vararg resolvers: TagResolver): Component =
        prefixed(getMessage(type, *resolvers))

    private fun prefixed(component: Component): Component {
        return prefix.append(component)
    }
}   