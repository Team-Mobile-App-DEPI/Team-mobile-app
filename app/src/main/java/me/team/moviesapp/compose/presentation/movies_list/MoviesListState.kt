package me.team.moviesapp.compose.presentation.movies_list

import me.team.moviesapp.compose.domain.Movie
import me.team.moviesapp.compose.presentation.main.UiText

data class MoviesListState(
    val isLoading: Boolean = false,
    val nowPlayingMovies: List<Movie> = emptyList(),
    val upcomingMovies: List<Movie> = emptyList(),
    val errorMsg: UiText? = null
)
