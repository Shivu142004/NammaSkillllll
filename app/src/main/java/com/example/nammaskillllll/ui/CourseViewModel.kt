package com.example.nammaskillllll.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammaskillllll.data.CourseRepository
import com.example.nammaskillllll.data.LocalCourseRepository
import com.example.nammaskillllll.models.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CourseViewModel(
    private val repository: CourseRepository = LocalCourseRepository()
) : ViewModel() {

    private val _allCourses = MutableStateFlow<List<CourseBatch>>(emptyList())
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedTrade = MutableStateFlow("All")
    val selectedTrade: StateFlow<String> = _selectedTrade

    private val _selectedDuration = MutableStateFlow("All")
    val selectedDuration: StateFlow<String> = _selectedDuration

    val filteredCourses: StateFlow<List<CourseBatch>> = combine(
        _allCourses, _searchQuery, _selectedTrade, _selectedDuration
    ) { courses, query, trade, duration ->
        courses.filter { course ->
            val matchesQuery = query.isEmpty() || 
                course.title.contains(query, ignoreCase = true) ||
                course.trade.contains(query, ignoreCase = true) ||
                course.center.name.contains(query, ignoreCase = true) ||
                course.center.district.contains(query, ignoreCase = true)
            
            val matchesTrade = trade == "All" || course.trade == trade
            
            val matchesDuration = when (duration) {
                "Short Term" -> course.durationType == DurationType.SHORT_TERM
                "Long Term" -> course.durationType == DurationType.LONG_TERM
                else -> true
            }

            matchesQuery && matchesTrade && matchesDuration
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadCourses()
    }

    private fun loadCourses() {
        viewModelScope.launch {
            _allCourses.value = repository.getCourseBatches()
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onTradeSelected(trade: String) {
        _selectedTrade.value = trade
    }

    fun onDurationSelected(duration: String) {
        _selectedDuration.value = duration
    }

    fun getCourseById(id: String): CourseBatch? {
        return _allCourses.value.find { it.id == id }
    }
}
