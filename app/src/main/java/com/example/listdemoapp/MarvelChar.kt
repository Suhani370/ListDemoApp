package com.example.listdemoapp

data class MarvelChar(
    val charName: String,
    val name: String,
    val imageRes: Int
)

fun getAllMarvelChars(): List<MarvelChar> {
    return listOf(
        MarvelChar("Thor", "Chris Hemsworth", R.drawable.thor),
        MarvelChar("Iron Man", "Robert Downey Jr.", R.drawable.ironman),
        MarvelChar("Hulk", "Mark Ruffalo", R.drawable.hulk),
        MarvelChar("Captain America", "Chris Evans", R.drawable.captain_america),
        MarvelChar("Black Widow", "Scarlett Johansson", R.drawable.black_widow),
        MarvelChar("Hawkeye", "Jeremy Renner", R.drawable.hawekey),
        MarvelChar("Spider-Man", "Tom Holland", R.drawable.spiderman),
        MarvelChar("Doctor Strange", "Benedict Cumberbatch", R.drawable.doctor_strange),
        MarvelChar("Black Panther", "Chadwick Boseman", R.drawable.black_panther),


    )
}
