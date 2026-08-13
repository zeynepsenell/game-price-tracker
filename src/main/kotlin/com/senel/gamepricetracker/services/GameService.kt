package com.senel.gamepricetracker.services

import com.senel.gamepricetracker.persistence.GameRepository
import com.senel.gamepricetracker.persistence.entities.Game
import org.springframework.stereotype.Service

@Service
class GameService(
    val gameRepository: GameRepository,
) {

    fun getAllGames(): List<Game> {
        return gameRepository.findAll()
    }
}