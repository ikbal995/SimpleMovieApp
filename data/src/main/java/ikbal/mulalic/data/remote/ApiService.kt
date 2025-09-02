package ikbal.mulalic.data.remote

import ikbal.mulalic.data.remote.model.MovieDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(@Query("page") page: Int? = 1): MovieDto

    @GET("movie/popular")
    suspend fun getPopularMovies(@Query("page") page: Int? = 1): MovieDto

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(@Query("page") page: Int? = 1): MovieDto

    @GET("movie/upcoming")
    suspend fun getUpcomingMovies(@Query("page") page: Int? = 1): MovieDto
}