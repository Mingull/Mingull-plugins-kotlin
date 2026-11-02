package nl.mingull.vanillagames.games.coinflip

import nl.mingull.vanillagames.games.Game
import nl.mingull.vanillagames.games.GameType
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import java.util.UUID

class CoinflipGame(id: UUID, val challenger: UUID, val opponent: UUID, val stake: ItemStack) :
    Game(id = id, type = GameType.COINFLIP, players = setOf(challenger, opponent)) {

    override fun createGui(player: Player) {
        TODO("Not yet implemented")
    }

    override fun openGui(player: Player) {
        TODO("Not yet implemented")
    }
}