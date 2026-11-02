package nl.mingull.vanillagames.commands.admin

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.minimessage.MiniMessage
import nl.mingull.core.menuKit.MenuManager
import nl.mingull.core.menuKit.PlayerMenuController
import nl.mingull.vanillagames.abstractions.PaperCommand
import nl.mingull.vanillagames.menus.TestMenu
import org.bukkit.entity.Player

object MenuCommand : PaperCommand() {
    override val builder: LiteralArgumentBuilder<CommandSourceStack>
        get() = Commands.literal("menu")
            .executes { run(it) }

    override fun run(ctx: CommandContext<CommandSourceStack>): Int {
        val player = ctx.source.sender
        player.sendMessage(MiniMessage.miniMessage().deserialize("<green>Opening Test Menu"))
        MenuManager.openMenu(TestMenu::class.java, player as Player)
        return Command.SINGLE_SUCCESS
    }
}