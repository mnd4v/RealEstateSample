package nazari.mahdi.realestate.presentation.common

import nazari.mahdi.realestate.domain.model.Listing
import nazari.mahdi.realestate.domain.model.ListingDetails

data class ListingUiModel(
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

fun Listing.toUiModel() = ListingUiModel(
    id = id,
    bedrooms = bedrooms,
    propertyType = propertyType,
    professional = professional,
    city = city,
    area = area,
    price = price,
    imageUrl = imageUrl,
    rooms = rooms,
)

fun ListingDetails.toUiModel() = ListingUiModel(
    id = id,
    bedrooms = bedrooms,
    propertyType = propertyType,
    professional = professional,
    city = city,
    area = area,
    price = price,
    imageUrl = imageUrl,
    rooms = rooms,
)