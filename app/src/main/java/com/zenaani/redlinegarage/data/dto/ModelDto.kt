package com.zenaani.redlinegarage.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ModelPagedDto(
    val content: List<ModelDto> = emptyList(),
    val last: Boolean,
    val page: Int,
    val pageSize: Int,
    val totalElements: Int,
    val totalPages: Int
)

@Serializable
data class ModelDto(
    val id: Int,
    val modelName: String,
    val variant: String? = null,
    val segment: String? = null,
    val imageUrl: String? = null,
)

@Serializable
data class BikeSearchPagedDto(
    val content: List<BikeSearchDto> = emptyList(),
    val last: Boolean,
    val page: Int,
    val pageSize: Int,
    val totalElements: Int,
    val totalPages: Int,
)

@Serializable
data class BikeSearchDto(
    val id: Int,
    val brandId: Int? = null,
    val brandName: String? = null,
    val modelName: String,
    val variant: String? = null,
    val segment: String? = null,
    val launchYear: String? = null,
    val glbModel: String? = null,
    val imageUrl: String? = null,
    val engineCc: Double? = null,
    val maxPowerBhp: Double? = null,
    val kerbWeightKg: Double? = null,
    val topSpeedKmh: Double? = null,
)