package com.example.balasai_assessment.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.balasai_assessment.model.Country
import com.example.balasai_assessment.network.RetrofitClient
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class CountryViewModel : ViewModel() {

    private val _countries = MutableLiveData<List<Country>>()
    val countries: LiveData<List<Country>> = _countries

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    init {
        fetchCountries()
    }

    private fun fetchCountries() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                val response = RetrofitClient.apiService.getCountries()
                _countries.value = response
            } catch (e: IOException) {
                _error.value = "Network error. Please check your internet connection."
            } catch (e: HttpException) {
                _error.value = "Server error: ${e.code()}"
            } catch (e: Exception) {
                _error.value = "Unexpected error: ${e.localizedMessage ?: "Unknown error"}"
            } finally {
                _loading.value = false
            }
        }
    }
}
