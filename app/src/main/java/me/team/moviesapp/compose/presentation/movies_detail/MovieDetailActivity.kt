package me.team.moviesapp.compose.presentation.movies_detail

import androidx.compose.runtime.Composable
import kotlinx.serialization.json.Json
import me.team.moviesapp.compose.core.BaseActivity
import me.team.moviesapp.compose.domain.Movie

class MovieDetailActivity : BaseActivity() {
    @Composable
    override fun InitView() {
        val movieStr = intent.getStringExtra("movie")
        movieStr?.let {
            val movie = Json.decodeFromString<Movie>(it)
            MovieDetailScreen(
                movie = movie,
                onBack = { finish() })
        }
    }
}