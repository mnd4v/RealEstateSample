package nazari.mahdi.realestate.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Destinations{
    @Serializable object Listings: Destinations()
    @Serializable data class Details(val id: Int): Destinations()
}