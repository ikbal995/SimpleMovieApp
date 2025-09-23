package ikbal.mulalic.simplemovieapp.movielist.composable

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.Pager
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil.compose.rememberAsyncImagePainter
import ikbal.mulalic.data.remote.NetworkState
import ikbal.mulalic.data.ui.model.Movie
import ikbal.mulalic.data.ui.model.MovieItem
import ikbal.mulalic.simplemovieapp.movielist.MovieListViewModel
import timber.log.Timber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreen(context: Context) {
    val viewModel: MovieListViewModel = hiltViewModel()
    val movies = viewModel.dummyMovieList.collectAsStateWithLifecycle()
    Column {
        TopAppBar(
            title = { Text("Ikbal Movie App") },
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            navigationIcon = {
                IconButton(onClick = { Timber.e("TEST123 navigation drawer clicked") }) { }
            },
            actions = {
                IconButton(onClick = { Timber.e("TEST123 actionButtonFirst clicked") }) { }
                IconButton(onClick = { Timber.e("TEST123 actionButtonSecond clicked") }) { }
            }
        )
        ViewPager()
        //MovieList()
        when (movies.value) {
            is NetworkState.Error -> Toast.makeText(
                context,
                "Error: ${(movies.value as NetworkState.Error).throwable.message}",
                Toast.LENGTH_LONG
            ).show()

            NetworkState.Loading -> CircularProgressIndicator()
            is NetworkState.Success<Movie> ->
                //DummyList((movies.value as NetworkState.Success<Movie>).data)
                MovieList(p)
        }
    }

}

@Composable
fun ViewPager() {
    TabRow(
        selectedTabIndex = 0
    ) {
        Tab(
            selected = true,
            onClick = { Timber.e("TEST123 Latest is clicked") },

            ) { Text("Latest") }
        Tab(
            selected = false,
            onClick = { Timber.e("TEST123 Recent movies is clicked") },

            ) { Text("Recent movies") }
        Tab(
            selected = false,
            onClick = { Timber.e("TEST123 Popular is clicked") },

            ) { Text("Popular") }
    }
}

@Composable
fun MovieList(pager: Pager<Int, MovieItem>) {
    val lazyPagingItems = pager.flow.collectAsLazyPagingItems()
    LazyColumn {
        items(
            lazyPagingItems.itemCount,
            key = lazyPagingItems.itemKey { it.id }) { index ->
        }
    }

}

@Composable
fun DummyList(movie: Movie) {
    LazyColumn {
        items(count = movie.movieItems.size) {
            Timber.e("TEST123 Dummylist called")
            movie.movieItems.map { movieItem -> MovieCard(movieItem) }
        }
    }
}

@Composable
fun MovieCard(movie: MovieItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter("https://image.tmdb.org/t/p/w500${movie.posterPath}"),
                contentDescription = movie.title,
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 16.dp)
            )
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = movie.title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Rating: ${movie.voteAverage}",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = movie.overview,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3
                )
            }
        }
    }
}