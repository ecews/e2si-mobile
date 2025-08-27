package org.ecews.e2si.core.navigations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.ecews.e2si.core.utils.SharedPrefHelper
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val sharedPrefHelper: SharedPrefHelper) : ViewModel() {
    val isLoggedIn: Boolean
        get() = sharedPrefHelper.getToken() != ""

    val isSpecialist: Boolean
        get() = sharedPrefHelper.getRoles()?.contains("STAFF") == false

    private val _isReady = MutableStateFlow(false)
    val isReady = _isReady.asStateFlow()
    init {
        viewModelScope.launch {
            delay(3000L)
            _isReady.value = true
        }
    }
}