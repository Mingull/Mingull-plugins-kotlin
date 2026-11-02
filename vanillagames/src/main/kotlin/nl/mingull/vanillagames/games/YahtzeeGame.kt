package nl.mingull.vanillagames.games

import org.bukkit.entity.Player
import java.util.UUID

class YahtzeeGame(id: UUID, playerOne: UUID, playerTwo: UUID, playerThree: UUID?, playerFour: UUID?) :
    Game(
        id = id,
        type = GameType.YAHTZEE,
        players = setOf(playerOne, playerTwo) + listOfNotNull(playerThree, playerFour)
    ) {
    override fun createGui(player: Player) {
        TODO("Not yet implemented")
    }

    override fun openGui(player: Player) {
        TODO("Not yet implemented")
    }
}