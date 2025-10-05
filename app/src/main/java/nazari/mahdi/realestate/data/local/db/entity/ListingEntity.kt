package nazari.mahdi.realestate.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import nazari.mahdi.realestate.domain.model.Listing

@Entity(tableName = "listings")
data class ListingEntity(
    @PrimaryKey val id: Int,
    val bedrooms: Int?,
    val propertyType: String,
    val professional: String,
    val city: String,
    val price: Double,
    val imageUrl: String?,
    val rooms: Int?,
    val area: Double,
)

fun ListingEntity.toDomain() = Listing(
    id = id,
    bedrooms = bedrooms,
    propertyType = propertyType,
    area = area,
    professional = professional,
    city = city,
    price = price,
    imageUrl = imageUrl,
    rooms = rooms,
)