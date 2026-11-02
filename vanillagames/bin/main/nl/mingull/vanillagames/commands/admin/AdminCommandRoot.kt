package nl.mingull.vanillagames.commands.admin

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.Component
import nl.mingull.vanillagames.abstractions.PaperCommand

object AdminCommandRoot : PaperCommand() {
    override val builder: LiteralArgumentBuilder<CommandSourceStack>
        get() = Commands.literal("vanillagames")
            .requires { it.sender.hasPermission("vanillagames.admin") }
            .then(MenuCommand.builder)
            .then(PaginatedCommand.builder)
            // .then(ReloadRootCommand.createCommand())
            // .then(RunRootCommand.createCommand())
            //        .then(DebugCommand().createCommand())
            // .then(ListCommand.createCommand())
            .executes { run(it) }

    override fun run(ctx: CommandContext<CommandSourceStack>): Int {
        val sender = ctx.source.sender
        sender.sendMessage(
            Component.text(plugin.pluginMeta.displayName)
                .append(Component.newline())
            // .append(messages.getMessage(MessageType.))
        )
        return Command.SINGLE_SUCCESS
    }
}
