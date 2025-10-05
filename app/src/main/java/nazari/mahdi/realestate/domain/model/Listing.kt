package nazari.mahdi.realestate.domain.model

data class Listing(
    val id: Int,
    val bedrooms: Int?,
    val propertyType: String,
    val professional: String,
    val city: String,
    val price: Double,
    val imageUrl: String?,
    val rooms: Int?,
    val area: Double,
)