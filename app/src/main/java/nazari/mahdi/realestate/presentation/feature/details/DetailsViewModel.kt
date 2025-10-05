package nazari.mahdi.realestate.presentation.feature.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import nazari.mahdi.realestate.domain.usecase.GetListingDetailsUseCase
import nazari.mahdi.realestate.presentation.common.toUiModel
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCase: GetListingDetailsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(DetailsState())
    val state = _state.asStateFlow()

    private val id: Int =
        savedStateHandle.get<Int>("id")
            ?: throw IllegalArgumentException("listingId argument is required for DetailsViewModel")

    init {
        loadDetails(id)
    }

    private fun loadDetails(id: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            val result = useCase(id)
            result.onSuccess {
                val ui = it.toUiModel()
                _state.value = DetailsState(data = ui)
            }
            result.onFailure {
                _state.value = _state.value.copy(error = it.message)
            }
        }
    }
}