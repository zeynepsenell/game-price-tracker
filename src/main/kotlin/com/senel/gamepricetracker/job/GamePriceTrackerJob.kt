package com.senel.gamepricetracker.job

import com.senel.gamepricetracker.persistence.entities.PriceRecord
import com.senel.gamepricetracker.services.GameService
import com.senel.gamepricetracker.services.GameStoreConnectionService
import com.senel.gamepricetracker.services.NotificationSenderService
import com.senel.gamepricetracker.services.PriceRecordService
import com.senel.gamepricetracker.services.XBoxConnectionService
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.math.BigDecimal
import kotlin.math.log

@Component
class GamePriceTrackerJob(
    val notificationSenderService: NotificationSenderService,
    val priceRecordService: PriceRecordService,
    val gameService: GameService,
    private val storeServices: List<GameStoreConnectionService>
) {

    private val logger = LoggerFactory.getLogger(GamePriceTrackerJob::class.java)

    @Scheduled(cron = "0 0 0 * * *")
    fun checkGamePrices(){
        logger.info("Checking for game prices")
        val allGames = gameService.getAllGames()
        for(game in allGames){
            try {
                val storeService = storeServices.firstOrNull{it.supports(game.store)} ?: throw NotImplementedError()
                val latestPriceForGame = priceRecordService.getLastPriceForGame(game.id!!)?.price ?: BigDecimal("0.0")
                val newPriceRecord = PriceRecord(
                    game = game,
                    price = storeService.fetchCurrentPrice( game.storeAppId),
                )
                priceRecordService.save(newPriceRecord)

                notificationSenderService.sendNotification(newPriceRecord, latestPriceForGame)
                if (latestPriceForGame > newPriceRecord.price){
                    logger.info("Found new price for game ${game.gameName}")
                    notificationSenderService.sendNotification(newPriceRecord, latestPriceForGame)
                }
            }
            catch (ex: Exception){
                logger.error(ex.message, ex)
            }
        }
        logger.info("Game price tracker job is done")
    }
}