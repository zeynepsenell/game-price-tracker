package com.senel.gamepricetracker.services

import com.senel.gamepricetracker.client.XBoxClient
import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class XBoxConnectionService(
    private val xboxClient : XBoxClient
) : GameStoreConnectionService {

    override fun fetchCurrentPrice(storeAppId: String): BigDecimal {
        return xboxClient.fetchCurrentPrice(storeAppId)
    }

    override fun supports(store: String): Boolean {
        //TODO: Make matching better with enums
        return store.uppercase() == "XBOX"
    }
}