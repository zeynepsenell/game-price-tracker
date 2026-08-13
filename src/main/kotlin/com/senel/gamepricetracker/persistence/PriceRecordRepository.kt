package com.senel.gamepricetracker.persistence

import com.senel.gamepricetracker.persistence.entities.Game
import com.senel.gamepricetracker.persistence.entities.PriceRecord
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface PriceRecordRepository : JpaRepository<PriceRecord, Long> {

    @Query(
        value = """
            SELECT DISTINCT ON (game_id) * FROM price_record
            ORDER BY game_id, created_at DESC
        """,
        nativeQuery = true
    )
    fun getLatestPriceRecordsPerGame(): List<PriceRecord>?

    fun findFirstByGameIdOrderByCreatedAtDesc(gameId: Long): PriceRecord?
}