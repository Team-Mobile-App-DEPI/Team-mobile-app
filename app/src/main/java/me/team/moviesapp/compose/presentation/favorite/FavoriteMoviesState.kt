package me.team.moviesapp.compose.presentation.favorite

import me.team.moviesapp.compose.domain.Movie

data class FavoriteMoviesState(val favoriteMovies: List<Movie> = emptyList())
