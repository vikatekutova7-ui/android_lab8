package com.tekutova.anime_catalog.data
import  com.tekutova.anime_catalog.R
import  com.tekutova.anime_catalog.model.Anime
import com.tekutova.anime_catalog.model.Game

class Datasource {
//    fun loadAnimeList(): List<Anime> {
//        return listOf(
//            Anime(
//                titleResourceId = R.string.anime1,
//                descriptionResourceId = R.string.anime1_description,
//                imageResourceId = R.drawable.anime1
//            ),
//            Anime(
//                titleResourceId = R.string.anime2,
//                descriptionResourceId = R.string.anime2_description,
//                imageResourceId = R.drawable.anime2
//            ),
//            Anime(
//                titleResourceId = R.string.anime3,
//                descriptionResourceId = R.string.anime3_description,
//                imageResourceId = R.drawable.anime3
//            ),
//            Anime(
//                titleResourceId = R.string.anime4,
//                descriptionResourceId = R.string.anime4_description,
//                imageResourceId = R.drawable.anime4
//            ),
//            Anime(
//                titleResourceId = R.string.anime5,
//                descriptionResourceId = R.string.anime5_description,
//                imageResourceId = R.drawable.anime5
//            ),
//            Anime(
//                titleResourceId = R.string.anime6,
//                descriptionResourceId = R.string.anime6_description,
//                imageResourceId = R.drawable.anime6
//            ),
//            Anime(
//                titleResourceId = R.string.anime7,
//                descriptionResourceId = R.string.anime7_description,
//                imageResourceId = R.drawable.anime7
//            ),
//            Anime(
//                titleResourceId = R.string.anime8,
//                descriptionResourceId = R.string.anime8_description,
//                imageResourceId = R.drawable.anime8
//            ),
//            Anime(
//                titleResourceId = R.string.anime9,
//                descriptionResourceId = R.string.anime9_description,
//                imageResourceId = R.drawable.anime9
//            ),
//            Anime(
//                titleResourceId = R.string.anime10,
//                descriptionResourceId = R.string.anime10_description,
//                imageResourceId = R.drawable.anime10
//            )
//        )
        fun loadGameList(): List<Game> {
            return listOf(
                Game(
                    titleResourceId = R.string.game1,
                    descriptionResourceId = R.string.game1_description,
                    imageResourceId = R.drawable.item1
                ),
                Game(
                    titleResourceId = R.string.game2,
                    descriptionResourceId = R.string.game2_description,
                    imageResourceId = R.drawable.item2
                ),
                Game(
                    titleResourceId = R.string.game3,
                    descriptionResourceId = R.string.game3_description,
                    imageResourceId = R.drawable.item3
                ),
                Game(
                    titleResourceId = R.string.game4,
                    descriptionResourceId = R.string.game4_description,
                    imageResourceId = R.drawable.item4
                ),
                Game(
                    titleResourceId = R.string.game5,
                    descriptionResourceId = R.string.game5_description,
                    imageResourceId = R.drawable.item5
                ),
                Game(
                    titleResourceId = R.string.game6,
                    descriptionResourceId = R.string.game6_description,
                    imageResourceId = R.drawable.item6
                ),
                Game(
                    titleResourceId = R.string.game7,
                    descriptionResourceId = R.string.game7_description,
                    imageResourceId = R.drawable.item7
                ),
                Game(
                    titleResourceId = R.string.game8,
                    descriptionResourceId = R.string.game8_description,
                    imageResourceId = R.drawable.item8
                ),
                Game(
                    titleResourceId = R.string.game9,
                    descriptionResourceId = R.string.game9_description,
                    imageResourceId = R.drawable.item9
                ),
                Game(
                    titleResourceId = R.string.game10,
                    descriptionResourceId = R.string.game10_description,
                    imageResourceId = R.drawable.item10
                )
            )
        }
    }
