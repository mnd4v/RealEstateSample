package nazari.mahdi.realestate.data.remote.dto

import nazari.mahdi.realestate.data.local.db.entity.ListingEntity

data class ListingDto(
    val id: Int,
    val bedrooms: Int?,
    val area: Double,
    val propertyType: String,
    val professional: String,
    val offerType: Int,
    val city: String,
    val price: Double,
    val url: String?,
    val rooms: Int?
)

fun ListingDto.toEntity() = ListingEntity(
    id = id,
    bedrooms = bedrooms,
    propertyType = propertyType,
    area = area,
    professional = professional,
    city = city,
    price = price,
    imageUrl = url,
    rooms = rooms,
)