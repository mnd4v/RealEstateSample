package nazari.mahdi.realestate.presentation.feature.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import nazari.mahdi.realestate.domain.usecase.GetListingsUseCase
import nazari.mahdi.realestate.presentation.common.toUiModel
import javax.inject.Inject

@HiltViewModel
class ListingsViewModel @Inject constructor(
    private val useCase: GetListingsUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ListingState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            loadListings()
            refresh()
        }
    }

    fun loadListings() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            useCase().collect {
                val ui = it.map { it.toUiModel() }
                _state.value = ListingState(data = ui)
            }
        }
    }

    fun refresh(){
        viewModelScope.launch {
            useCase.refresh()
        }
    }
}