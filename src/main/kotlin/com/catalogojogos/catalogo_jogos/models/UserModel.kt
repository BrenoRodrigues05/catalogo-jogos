package com.catalogojogos.catalogo_jogos.models

import com.catalogojogos.catalogo_jogos.models.enums.UserType
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn

@Entity(name = "users")
data class UserModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long,

    @Column
    var name: String,

    @Column
    var age: Int,

    @Column
    var email: String,

    @Column
    var password: String,

    @Column
    @Enumerated(EnumType.STRING)
    var userType: UserType,

    @ElementCollection
    @CollectionTable(name = "user_published_games", joinColumns = [JoinColumn(name = "user_id")])
    @Column(name = "game_name")
    var publishedGames: MutableList<String> = mutableListOf(),

    @ElementCollection
    @CollectionTable(name = "user_favorite_games", joinColumns = [JoinColumn(name = "user_id")])
    @Column(name = "game_name")
    var favoriteGames: MutableList<String> = mutableListOf(),
)
