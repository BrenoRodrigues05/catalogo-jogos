package com.catalogojogos.catalogo_jogos.models

import com.catalogojogos.catalogo_jogos.models.enums.AgeRanting
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn

@Entity(name = "games")
data class GamesModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long,

    @Column
    var name: String,

    @Column
    var description: String,

    @Column
    var ageRanting: AgeRanting,

    @ElementCollection
    @CollectionTable(name = "game_genres", joinColumns = [JoinColumn(name = "game_id")])
    @Column(name = "genre")
    var genres: MutableList<String> = mutableListOf(),
)
