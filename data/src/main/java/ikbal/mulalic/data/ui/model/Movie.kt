package ikbal.mulalic.data.ui.model

data class Movie(
    val dates: DateItem,
    val page: Int,
    val movieItems: List<MovieItem>,
    val totalPages: Int,
    val totalResults: Int
)

data class DateItem(
    val maximum: String,
    val minimum: String
)

data class MovieItem(
    val id: Long,
    val originalTitle: String,
    val overview: String,
    val popularity: Double,
    val posterPath: String,
    val releaseDate: String,
    val title: String,
    val haveVideo: Boolean,
    val voteAverage: Double,
    val voteCount: Int
)