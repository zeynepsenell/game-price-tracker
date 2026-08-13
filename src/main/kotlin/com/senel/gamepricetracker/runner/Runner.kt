package com.senel.gamepricetracker.runner

import com.senel.gamepricetracker.job.GamePriceTrackerJob
import com.senel.gamepricetracker.persistence.GameRepository
import com.senel.gamepricetracker.persistence.entities.Game
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class StartupTestRunner(
    private val gameRepository: GameRepository,
    private val gamePriceScheduledJob: GamePriceTrackerJob
) : CommandLineRunner {

    private val logger = LoggerFactory.getLogger(javaClass)

    override fun run(vararg args: String) {
        logger.info("🧪 Starting Manual Test Runner...")

        if (gameRepository.count() == 1L) {
            val testGame = Game(
                gameName = "Split Fiction",
                store = "XBOX",
                storeAppId = "9N1WXXD1RL8D",
            )
            gameRepository.save(testGame)
        }

        logger.info("Triggering price check job...")
        gamePriceScheduledJob.checkGamePrices()

        logger.info("Manual Test Runner Complete!")
    }
}