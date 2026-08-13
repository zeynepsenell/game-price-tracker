package com.senel.gamepricetracker.services

import com.senel.gamepricetracker.persistence.entities.Game
import com.senel.gamepricetracker.persistence.entities.PriceRecord
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono
import java.math.BigDecimal

@Service
class NotificationSenderService(
    @Value("\${telegram.bot-token}") private val botToken: String,
    @Value("\${telegram.chat-id}") private val chatId: String,
    webClientBuilder: WebClient.Builder
){
    private val logger = LoggerFactory.getLogger(NotificationSenderService::class.java)

    private val webClient = webClientBuilder
        .baseUrl("https://api.telegram.org")
        .build()

    fun sendNotification(newPriceRecord: PriceRecord, oldPrice: BigDecimal) {
        val message = "A discount! The current price of ${newPriceRecord.game.gameName} is ${newPriceRecord.price}," +
                "old price: $oldPrice"

        val payload = mapOf(
            "chat_id" to chatId,
            "text" to message,
            "parse_mode" to "Markdown"
        )
        try {
            webClient.post()
                .uri("/bot$botToken/sendMessage")
                .bodyValue(payload)
                .retrieve()
                .bodyToMono<String>()
                .block()

            logger.info("Notification sent successfully!")

        } catch (e: Exception) {
            logger.error("Failed to send notification: ${e.message}")
        }
    }

}