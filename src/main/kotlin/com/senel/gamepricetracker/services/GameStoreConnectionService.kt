package com.senel.gamepricetracker.services

import com.senel.gamepricetracker.client.XBoxClient
import java.math.BigDecimal

interface GameStoreConnectionService {
    fun fetchCurrentPrice(storeAppId: String): BigDecimal

    fun supports(store: String): Boolean
}