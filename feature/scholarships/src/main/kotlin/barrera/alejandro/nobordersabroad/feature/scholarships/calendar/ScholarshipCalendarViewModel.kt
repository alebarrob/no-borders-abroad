package barrera.alejandro.nobordersabroad.feature.scholarships.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import barrera.alejandro.nobordersabroad.domain.model.Scholarship
import barrera.alejandro.nobordersabroad.domain.use_case.GetScholarshipsByDeadlineMonth
import barrera.alejandro.nobordersabroad.feature.scholarships.mapper.toScholarshipUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class ScholarshipCalendarViewModel @Inject constructor(
    private val getScholarshipsByDeadlineMonth: GetScholarshipsByDeadlineMonth
) : ViewModel() {
    private val visibleYearMonth = MutableStateFlow(YearMonth.now())
    private val refreshTrigger = MutableStateFlow(0)

    private val _uiEvent = MutableSharedFlow<ScholarshipCalendarUiEvent>(extraBufferCapacity = 1)
    val uiEvent = _uiEvent.asSharedFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ScholarshipCalendarState> =
        combine(visibleYearMonth, refreshTrigger) { yearMonth, _ -> yearMonth }
            .flatMapLatest { yearMonth ->
                getScholarshipsByDeadlineMonth(year = yearMonth.year, month = yearMonth.monthValue)
                    .map<List<Scholarship>, ScholarshipCalendarState> { scholarships ->
                        ScholarshipCalendarState.Success(
                            yearMonth = yearMonth,
                            scholarships = scholarships.map { scholarship ->
                                scholarship.toScholarshipUi()
                            }
                        )
                    }
                    .onStart { emit(value = ScholarshipCalendarState.Loading) }
            }
            .catch { emit(value = ScholarshipCalendarState.Failure) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = ScholarshipCalendarState.Loading
            )

    fun onEvent(event: ScholarshipCalendarEvent) {
        when (event) {
            is ScholarshipCalendarEvent.NextMonthClicked -> visibleYearMonth.update { yearMonth ->
                yearMonth.plusMonths(1)
            }

            is ScholarshipCalendarEvent.PreviousMonthClicked -> visibleYearMonth.update { yearMonth ->
                yearMonth.minusMonths(1)
            }

            is ScholarshipCalendarEvent.DaySelected -> {
                viewModelScope.launch {
                    _uiEvent.emit(
                        ScholarshipCalendarUiEvent.NavigateToScholarshipsByDayScreen(
                            dateIso = event.date.toString()
                        )
                    )
                }
            }

            is ScholarshipCalendarEvent.Retry -> {
                refreshTrigger.update { attempts -> attempts + 1 }
            }
        }
    }
}