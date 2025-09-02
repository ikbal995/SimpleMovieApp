package ikbal.mulalic.data.remote.model

import ikbal.mulalic.data.ui.model.DateItem
import ikbal.mulalic.data.ui.model.Movie
import ikbal.mulalic.data.ui.model.MovieItem
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDto(
    val dates: DateItemDto,
    val page: Int,
    @SerialName("results") val movieItems: List<MovieItemDto>,
    @SerialName("total_pages") val totalPages: Int,
    @SerialName("total_results") val totalResults: Int
)

@Serializable
data class DateItemDto(
    val maximum: String,
    val minimum: String
)

@Serializable
data class MovieItemDto(
    val id: Long,
    @SerialName("original_title") val originalTitle: String,
    val overview: String,
    val popularity: Double,
    @SerialName("poster_path") val posterPath: String,
    @SerialName("release_date") val releaseDate: String,
    val title: String,
    @SerialName("video") val haveVideo: Boolean,
    @SerialName("vote_average") val voteAverage: Double,
    @SerialName("vote_count") val voteCount: Int
)

fun MovieDto.toUiModel() = Movie(
    dates = dates.toUiModel(),
    page = page,
    movieItems = movieItems.map { it.toUiModel() },
    totalPages = totalPages,
    totalResults = totalResults
)

fun DateItemDto.toUiModel() = DateItem(
    minimum = minimum,
    maximum = maximum
)

fun MovieItemDto.toUiModel() = MovieItem(
    id = id,
    originalTitle = originalTitle,
    overview = overview,
    popularity = popularity,
    posterPath = posterPath,
    releaseDate = releaseDate,
    title = title,
    haveVideo = haveVideo,
    voteAverage = voteAverage,
    voteCount = voteCount
)
