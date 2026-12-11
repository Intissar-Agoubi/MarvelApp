package es.dam.psp.marvelapp.features.superheroes.data

import es.dam.psp.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import es.dam.psp.marvelapp.features.superheroes.domain.SuperHero
import es.dam.psp.marvelapp.features.superheroes.domain.SuperHeroRepository

class SuperHeroDataRepository(superHeroXmlLocalDataSource: SuperHeroXmlLocalDataSource) :
    SuperHeroRepository {

    private val baseUrl = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/md/"

    override fun getAll(): List<SuperHero> {
        return listOf(
            SuperHero("0", "Supergirl", "supergirl", baseUrl + "643-supergirl.jpg"),
            SuperHero("1", "Superman", "superman", baseUrl + "644-superman.jpg"),
            SuperHero("2", "Batman", "batman", baseUrl + "70-batman.jpg"),
            SuperHero("3", "Spider-Man", "spider-man", baseUrl + "620-spider-man.jpg"),
            SuperHero("4", "Iron Man", "iron-man", baseUrl + "346-iron-man.jpg"),
            SuperHero("5", "Wonder Woman", "wonder-woman", baseUrl + "720-wonder-woman.jpg"),
            SuperHero("6", "Hulk", "hulk", baseUrl + "332-hulk.jpg"),
            SuperHero("7", "Thor", "thor", baseUrl + "659-thor.jpg"),
            SuperHero("8", "Black Widow", "black-widow", baseUrl + "107-black-widow.jpg"),
            SuperHero("9", "Captain America", "captain-america", baseUrl + "149-captain-america.jpg"),
            SuperHero("10", "Flash", "flash", baseUrl + "263-flash.jpg"),
            SuperHero("11", "Aquaman", "aquaman", baseUrl + "38-aquaman.jpg"),
            SuperHero("12", "Storm", "storm", baseUrl + "638-storm.jpg"),
            SuperHero("13", "Black Panther", "black-panther", baseUrl + "106-black-panther.jpg"),
            SuperHero("14", "Doctor Strange", "doctor-strange", baseUrl + "226-doctor-strange.jpg")
        )
    }
}