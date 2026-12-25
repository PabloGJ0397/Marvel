package edu.pablogj0397.marvelapp.features.superheroes.data

import edu.pablogj0397.marvelapp.features.superheroes.data.local.xml.SuperheroXmlLocalDataSource
import edu.pablogj0397.marvelapp.features.superheroes.data.remote.mock.SuperHeroMockRemoteDataSource
import edu.pablogj0397.marvelapp.features.superheroes.domain.SuperHero
import edu.pablogj0397.marvelapp.features.superheroes.domain.SuperHeroRepository

/**
 * Clase encargada de gestionar la fuente de datos: xml, base de datos, API, etc.
 */
class SuperheroDataRepository (private val xmlLocalDataSource: SuperheroXmlLocalDataSource,
    private val superHeroMockRemoteDataSource: SuperHeroMockRemoteDataSource
):
    SuperHeroRepository {
    override suspend fun getAll(): List<SuperHero> {
        val savedSource = xmlLocalDataSource.findAll()
        if (savedSource.isNotEmpty()){
            return savedSource
        }
        val newSource = superHeroMockRemoteDataSource.obtainAll()
        xmlLocalDataSource.save(newSource)
        return newSource

    }

    override suspend fun update(superHero: SuperHero) {
        xmlLocalDataSource.save(superHeroMockRemoteDataSource.obtainAll())
        xmlLocalDataSource.update(superHero)
    }

}