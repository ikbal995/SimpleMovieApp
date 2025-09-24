package ikbal.mulalic.simplemovieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import ikbal.mulalic.simplemovieapp.movielist.MovieListViewModel
import ikbal.mulalic.simplemovieapp.movielist.composable.MovieScreen
import ikbal.mulalic.simplemovieapp.ui.theme.SimpleMovieAppTheme
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val viewModel: MovieListViewModel by viewModels()
        super.onCreate(savedInstanceState)
        val movies = viewModel.dummyMovieList.value
        enableEdgeToEdge()
        setContent {
            SimpleMovieAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize().statusBarsPadding()) { innerPadding ->
                    MovieScreen(this@MainActivity)
                }
            }
        }
    }
}