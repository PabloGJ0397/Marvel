package edu.pablogj0397.marvelapp.features.superheroes.domain

interface SuperHeroRepository {
    suspend fun getAll(): List<SuperHero>
    suspend fun update (superHero: SuperHero)
}