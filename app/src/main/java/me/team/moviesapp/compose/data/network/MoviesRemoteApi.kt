package me.team.moviesapp.compose.data.network

import me.team.moviesapp.compose.data.dto.MovieActorsDto
import me.team.moviesapp.compose.data.dto.MoviesResponseDto
import me.team.moviesapp.compose.domain.DataError
import me.team.moviesapp.compose.domain.Result

interface MoviesRemoteApi {

    suspend fun fetchNowPlayingMovies(): Result<MoviesResponseDto, DataError.Remote>
    suspend fun fetchUpcomingMovies(): Result<MoviesResponseDto, DataError.Remote>
    suspend fun fetchMovieActors(movieId: Int): Result<MovieActorsDto, DataError.Remote>
}