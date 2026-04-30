package com.example.quizappsjetpackcompose.presentation.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizappsjetpackcompose.Common.Resource
import com.example.quizappsjetpackcompose.domain.model.usecases.GetQuizzesUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(private val getQuizzesUseCases: GetQuizzesUseCases): ViewModel() {

    private val _quizlist = MutableStateFlow(StateQuizScreen())
    val quizlist = _quizlist.asStateFlow()

    fun onEvent(event: EventQuizScreen) {
        when (event) {
            is EventQuizScreen.GetQuizzes -> {
                getQuizzes(event.numQuestions, event.category, event.difficulty, event.type)
            }
            else -> {}
        }
    }

    private fun getQuizzes(amount: Int, category: Int, difficulty: String, type: String) {
        viewModelScope.launch {
            getQuizzesUseCases(amount, category, difficulty, type).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _quizlist.value = StateQuizScreen(isLoading = true)
                    }
                    is Resource.Success -> {
                        _quizlist.value = StateQuizScreen(data = resource.data.orEmpty())
                    }

                    is Resource.Error<*> -> {
                        _quizlist.value = StateQuizScreen(
                            error = resource.message ?: "Unable to load questions. Please try again."
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}
