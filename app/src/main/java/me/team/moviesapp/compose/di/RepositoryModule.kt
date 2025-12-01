package me.team.moviesapp.compose.di

import me.team.moviesapp.compose.data.repository.MoviesRepositoryImpl
import me.team.moviesapp.compose.domain.MoviesRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::MoviesRepositoryImpl).bind<MoviesRepository>()
}