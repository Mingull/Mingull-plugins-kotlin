package nl.mingull.vanillagames.abstractions

import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import io.papermc.paper.command.brigadier.CommandSourceStack
import nl.mingull.vanillagames.VanillaGamesPlugin
import nl.mingull.vanillagames.messages.Messages

abstract class PaperCommand {
    protected val plugin: VanillaGamesPlugin
        get() = VanillaGamesPlugin.instance
    protected val messages: Messages
        get() = plugin.messages

    abstract val builder: LiteralArgumentBuilder<CommandSourceStack>
    protected abstract fun run(ctx: CommandContext<CommandSourceStack>): Int
}