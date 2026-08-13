package com.senel.gamepricetracker.persistence.entities

import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.math.BigDecimal
import java.time.Instant

@Entity
class PriceRecord (

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    val id : Long? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id")
    val game: Game,
    val price: BigDecimal,
    val createdAt: Instant = Instant.now(),
    )