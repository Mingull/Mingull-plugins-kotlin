package nl.mingull.vanillagames.commands.admin

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.minimessage.MiniMessage
import nl.mingull.core.menuKit.MenuManager
import nl.mingull.core.menuKit.PaginatedMenu
import nl.mingull.vanillagames.abstractions.PaperCommand
import nl.mingull.vanillagames.menus.TestPagination
import org.bukkit.entity.Player

object PaginatedCommand : PaperCommand() {
    override val builder: LiteralArgumentBuilder<CommandSourceStack>
        get() = Commands.literal("paginated")
            .executes { run(it) }

    override fun run(ctx: CommandContext<CommandSourceStack>): Int {
        val player = ctx.source.sender
        player.sendMessage(MiniMessage.miniMessage().deserialize("<green>Opening Test Menu"))
        MenuManager.openMenu(TestPagination::class.java, player as Player)
        return Command.SINGLE_SUCCESS
    }
}