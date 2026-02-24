package barrera.alejandro.nobordersabroad.feature.scholarships.by_deadline_day

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineDay
import barrera.alejandro.nobordersabroad.feature.scholarships.mapper.toScholarshipItemUi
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
import java.time.LocalDate

@HiltViewModel(assistedFactory = ScholarshipsByDeadlineDayViewModel.Factory::class)
class ScholarshipsByDeadlineDayViewModel @AssistedInject constructor(
    getScholarshipsByDeadlineDay: GetScholarshipsByDeadlineDay,
    @Assisted private val dateIso: String
) : ViewModel() {
    private val refreshTrigger = MutableStateFlow(0)

    private val _uiEvent = MutableSharedFlow<ScholarshipsByDeadlineDayUiEvent>(extraBufferCapacity = 1)
    val uiEvent = _uiEvent.asSharedFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ScholarshipsByDeadlineDayState> = refreshTrigger
        .flatMapLatest {
            getScholarshipsByDeadlineDay(date = LocalDate.parse(dateIso))
                .map<List<Scholarship>, ScholarshipsByDeadlineDayState> { scholarships ->
                    ScholarshipsByDeadlineDayState.Success(
                        scholarships = scholarships.map { scholarship ->
                            scholarship.toScholarshipItemUi()
                        }
                    )
                }
                .onStart { emit(ScholarshipsByDeadlineDayState.Loading) }
                .catch { emit(ScholarshipsByDeadlineDayState.Failure) }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ScholarshipsByDeadlineDayState.Loading
        )

    fun onEvent(event: ScholarshipsByDeadlineDayEvent) {
        when (event) {
            is ScholarshipsByDeadlineDayEvent.ScholarshipSelected -> {
                viewModelScope.launch {
                    _uiEvent.emit(
                        ScholarshipsByDeadlineDayUiEvent.NavigateToScholarshipDetailsScreen(
                            id = event.id,
                            title = event.title
                        )
                    )
                }
            }

            is ScholarshipsByDeadlineDayEvent.Retry -> {
                refreshTrigger.update { attempts -> attempts + 1 }
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(dateIso: String): ScholarshipsByDeadlineDayViewModel
    }
}