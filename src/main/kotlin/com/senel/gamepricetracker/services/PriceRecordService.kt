package com.senel.gamepricetracker.services

import com.senel.gamepricetracker.persistence.PriceRecordRepository
import com.senel.gamepricetracker.persistence.entities.PriceRecord
import org.springframework.stereotype.Service

@Service
class PriceRecordService(
  val priceRecordRepository: PriceRecordRepository
){
    fun getLastPriceForGame(gameId: Long): PriceRecord?{
        return priceRecordRepository.findFirstByGameIdOrderByCreatedAtDesc(gameId)
    }

    fun save(priceRecord: PriceRecord): PriceRecord = priceRecordRepository.save(priceRecord)
}