package nazari.mahdi.realestate.presentation.feature.details

import nazari.mahdi.realestate.presentation.common.ListingUiModel

data class DetailsState(
    val isLoading: Boolean = false,
    val data: ListingUiModel? = null,
    val error: String? = null,
)