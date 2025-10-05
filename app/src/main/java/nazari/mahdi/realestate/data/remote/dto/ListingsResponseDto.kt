package nazari.mahdi.realestate.data.remote.dto

data class ListingsResponseDto(
    val items: List<ListingDto>,
    val totalCount: Int
)