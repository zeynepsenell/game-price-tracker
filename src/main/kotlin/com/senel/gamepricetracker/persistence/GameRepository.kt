package com.senel.gamepricetracker.persistence

import com.senel.gamepricetracker.persistence.entities.Game
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface GameRepository : JpaRepository<Game, Long>