package nazari.mahdi.realestate.data.remote.api

import nazari.mahdi.realestate.data.remote.dto.ListingDetailsDto
import nazari.mahdi.realestate.data.remote.dto.ListingDto
import nazari.mahdi.realestate.data.remote.dto.ListingsResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ListingService {
    @GET("listings.json")
    suspend fun getListing(): ListingsResponseDto

    @GET("listings/{id}.json")
    suspend fun getListingDetails(@Path("id") id: Int): ListingDetailsDto
}