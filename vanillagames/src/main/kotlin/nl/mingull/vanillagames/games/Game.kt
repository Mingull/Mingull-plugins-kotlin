package nl.mingull.vanillagames.games

import org.bukkit.entity.Player
import java.util.UUID

abstract class Game(val id: UUID, val type: GameType, val players: Set<UUID>) {
    var state: GameState = GameState.PENDING
        private set

    fun activate() {
        state = GameState.ACTIVE
    }

    fun finish() {
        state = GameState.FINISHED
    }

    abstract fun createGui(player: Player)

    abstract fun openGui(player: Player)
}