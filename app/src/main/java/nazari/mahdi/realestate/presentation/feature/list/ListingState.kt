package nazari.mahdi.realestate.presentation.feature.list

import nazari.mahdi.realestate.presentation.common.ListingUiModel

data class ListingState(
    val isLoading: Boolean = false,
    val data: List<ListingUiModel> = emptyList(),
    val error: String? = null,
)