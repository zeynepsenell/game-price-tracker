package com.senel.gamepricetracker.domain

import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal

data class XBoxResponse(
    @JsonProperty("Products") val products: List<XboxProduct> = emptyList()
)

data class XboxProduct(
    @JsonProperty("DisplaySkuAvailabilities") val displaySkuAvailabilities: List<XboxSku> = emptyList()
)

data class XboxSku(
    @JsonProperty("Availabilities") val availabilities: List<XboxAvailability> = emptyList()
)

data class XboxAvailability(
    @JsonProperty("OrderManagementData") val orderManagementData: XboxOrderManagement?
)

data class XboxOrderManagement(
    @JsonProperty("Price") val price: XboxPrice?
)

data class XboxPrice(
    @JsonProperty("ListPrice") val listPrice: BigDecimal
)