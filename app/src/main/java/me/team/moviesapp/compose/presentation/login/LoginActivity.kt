package me.team.moviesapp.compose.presentation.login

import android.content.Intent
import androidx.compose.runtime.Composable
import me.team.moviesapp.compose.core.BaseActivity
import me.team.moviesapp.compose.presentation.main.MainActivity

class LoginActivity : BaseActivity() {
    @Composable
    override fun InitView() {
        LoginScreen {
            val mainIntent = Intent(this@LoginActivity, MainActivity::class.java)
            startActivity(mainIntent)
            finish()
        }
    }
}