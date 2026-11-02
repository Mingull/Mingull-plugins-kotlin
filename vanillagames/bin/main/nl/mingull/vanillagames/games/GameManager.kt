package nl.mingull.vanillagames.games

import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

class GameManager {

    private val pending = mutableMapOf<UUID, Game>()
    private val active = mutableMapOf<UUID, Game>()

    fun create(game: Game): Boolean {
        if (pending.containsKey(game.id) || active.containsKey(game.id)) {
            return false
        }

        pending[game.id] = game
        return true
    }

    fun get(id: UUID): Game? =
        pending[id] ?: active[id]

    fun remove(id: UUID): Game? =
        pending.remove(id) ?: active.remove(id)

    fun getAll(): Collection<Game> =
        pending.values + active.values

    fun findByPlayer(player: UUID): Game? =
        (pending.values + active.values).firstOrNull { player in it.players }

    fun isPlaying(player: UUID): Boolean =
        findByPlayer(player) != null
}
