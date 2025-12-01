package me.team.moviesapp.compose.core

import kotlinx.serialization.Serializable
import me.team.moviesapp.compose.domain.Movie

@Serializable
object MoviesListRoute

@Serializable
data class MovieDetailRoute(val movie: Movie)

@Serializable
object FavoriteMoviesRoute

@Serializable
object SearchMoviesRoute

@Serializable
object SettingsRoute