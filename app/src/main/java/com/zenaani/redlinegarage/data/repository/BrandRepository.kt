package com.zenaani.redlinegarage.data.repository

import com.zenaani.redlinegarage.data.dto.AccessoryDto
import com.zenaani.redlinegarage.data.dto.AccessoryPagedDto
import com.zenaani.redlinegarage.data.dto.BikeDetailsDto
import com.zenaani.redlinegarage.data.dto.BikeSearchPagedDto
import com.zenaani.redlinegarage.data.remote.ApiService
import com.zenaani.redlinegarage.data.dto.BrandPagedDto
import com.zenaani.redlinegarage.data.dto.ModelPagedDto
import com.zenaani.redlinegarage.data.dto.PerformanceCurvePointDto
import com.zenaani.redlinegarage.data.dto.UserReviewPagedDto
import retrofit2.Response
import javax.inject.Inject

class BrandRepository @Inject constructor(private val apiService: ApiService) {

    private suspend inline fun <T> safeCall(crossinline call: suspend () -> Response<T>): Result<T> =
        runCatching {
            val response = call()
            if (response.isSuccessful) {
                response.body() ?: throw Exception("Response body is null")
            } else {
                throw Exception("API Error: ${response.code()}")
            }
        }

    suspend fun getBrands(): Result<BrandPagedDto> = safeCall { apiService.getBrands() }

    suspend fun getModels(brandId: Int): Result<ModelPagedDto> = safeCall { apiService.getModels(brandId) }

    suspend fun getBikeDetails(modelId: Int): Result<BikeDetailsDto> = safeCall { apiService.getBikeDetails(modelId) }

    suspend fun getPerformanceCurve(bikeId: Int): Result<List<PerformanceCurvePointDto>> =
        safeCall { apiService.getPerformanceCurve(bikeId) }

    suspend fun getAccessories(bikeId: Int): Result<AccessoryPagedDto> = safeCall { apiService.getAccessories(bikeId) }

    suspend fun getUserReviews(accessoryId: Int): Result<UserReviewPagedDto> =
        safeCall { apiService.getUserReviews(accessoryId) }

    suspend fun getAccessoryDetails(accessoryId: Int): Result<AccessoryDto> =
        safeCall { apiService.getAccessory(accessoryId) }

    suspend fun search(query: String): Result<BikeSearchPagedDto> = safeCall { apiService.search(query) }

}