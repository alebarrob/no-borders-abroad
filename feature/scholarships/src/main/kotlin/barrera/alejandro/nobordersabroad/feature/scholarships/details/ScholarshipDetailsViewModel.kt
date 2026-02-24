package barrera.alejandro.nobordersabroad.feature.scholarships.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipDetails
import barrera.alejandro.nobordersabroad.feature.scholarships.mapper.toScholarshipDetailsUi
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ScholarshipDetailsViewModel.Factory::class)
class ScholarshipDetailsViewModel @AssistedInject constructor(
    private val getScholarshipDetails: GetScholarshipDetails,
    @Assisted private val id: String
) : ViewModel() {
    private val refreshTrigger = MutableStateFlow(0)

    private val _uiEvent = MutableSharedFlow<ScholarshipDetailsUiEvent>(extraBufferCapacity = 1)
    val uiEvent = _uiEvent.asSharedFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ScholarshipDetailsState> = refreshTrigger
        .flatMapLatest {
            getScholarshipDetails(id = id)
                .map { scholarship ->
                    if (scholarship != null) {
                        ScholarshipDetailsState.Success(
                            scholarship = scholarship.toScholarshipDetailsUi()
                        )
                    } else {
                        ScholarshipDetailsState.Failure
                    }
                }
                .onStart { emit(ScholarshipDetailsState.Loading) }
                .catch { emit(ScholarshipDetailsState.Failure) }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ScholarshipDetailsState.Loading
        )

    fun onEvent(event: ScholarshipDetailsEvent) {
        when (event) {
            is ScholarshipDetailsEvent.ViewApplicationClicked -> {
                viewModelScope.launch {
                    _uiEvent.emit(
                        ScholarshipDetailsUiEvent.OpenUrl(event.url)
                    )
                }
            }

            is ScholarshipDetailsEvent.Retry -> {
                refreshTrigger.update { attempts -> attempts + 1 }
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(id: String): ScholarshipDetailsViewModel
    }
}