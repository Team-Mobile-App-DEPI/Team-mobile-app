package me.team.moviesapp.compose.di

import me.team.moviesapp.compose.data.database.DatabaseFactory
import me.team.moviesapp.compose.data.database.MoviesDatabase
import me.team.moviesapp.compose.presentation.favorite.FavoriteMoviesViewModel
import me.team.moviesapp.compose.presentation.movies_detail.MovieDetailViewModel
import me.team.moviesapp.compose.presentation.movies_list.MoviesListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val coreModule = module {
    viewModelOf(::MoviesListViewModel)
    viewModelOf(::MovieDetailViewModel)
    viewModelOf(::FavoriteMoviesViewModel)

    single { DatabaseFactory.create(get()) }
    single { get<MoviesDatabase>().moviesDao }
}