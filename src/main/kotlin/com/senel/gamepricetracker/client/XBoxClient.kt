package com.senel.gamepricetracker.client

import aQute.bnd.annotation.service.ServiceCapabilities
import com.senel.gamepricetracker.domain.XBoxResponse
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.bodyToMono
import java.math.BigDecimal

@Service
class XBoxClient (webClientBuilder: WebClient.Builder) {
    private val webClient: WebClient = webClientBuilder
        .baseUrl("https://displaycatalog.mp.microsoft.com/v7.0")
        .build()

    fun fetchCurrentPrice(storeAppId: String): BigDecimal {
        val response = webClient.get()
            .uri { uriBuilder ->
                uriBuilder.path("/products")
                    .queryParam("bigIds", storeAppId)
                    .queryParam("market", "DE")
                    .queryParam("languages", "de-DE")
                    .queryParam("MS-CV", "DUMMY.1")
                    .build()
            }
            .retrieve()
            .bodyToMono<XBoxResponse>()
            .block()

        return response?.products?.firstOrNull()
            ?.displaySkuAvailabilities?.firstOrNull()
            ?.availabilities?.firstOrNull()
            ?.orderManagementData?.price?.listPrice
            ?: throw RuntimeException("Could not get price from Xbox API for ID: $storeAppId")
    }
}