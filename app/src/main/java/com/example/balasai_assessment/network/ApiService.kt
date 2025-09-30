package com.example.balasai_assessment.network

import com.example.balasai_assessment.model.Country
import retrofit2.http.GET

interface ApiService {
    @GET("db25946fd77c5873b0303b858e861ce724e0dcd0/countries.json")
    suspend fun getCountries(): List<Country>
}
