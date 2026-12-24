package edu.pablogj0397.marvelapp.features.superheroes.data.remote.mock

import edu.pablogj0397.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroMockRemoteDataSource {
    fun obtainAll(): List<SuperHero>{
        return listOf(
            SuperHero("1","Nombre1","Slug1","https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/md/620-spider-man.jpg", "occupation1"),
            SuperHero("2","Nombre2","Slug2","https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/md/346-iron-man.jpg", "occupation2" ),
            SuperHero("3","Nombre3","Slug3","https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/md/332-hulk.jpg", "occupation3"),
            SuperHero("4","Nombre4","Slug4","https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/md/659-thor.jpg", "occupation4")
        )
    }
    fun update(superHero: SuperHero){

    }
}