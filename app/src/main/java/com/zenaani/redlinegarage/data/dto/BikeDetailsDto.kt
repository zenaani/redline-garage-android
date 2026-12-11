package com.zenaani.redlinegarage.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class BikeDetailsDto(
    val id: Long,
    val brandName: String,
    val modelName: String,
    val variant: String? = null,
    val segment: String? = null,
    val launchYear: String? = null,
    val glbModel: String? = null,
    val imageUrl: String? = null,
    val engine: EngineDto? = null,
    val performance: PerformanceDto? = null,
)

@Serializable
data class EngineDto(
    val engineCc: Double? = null,
    val engineType: String? = null,
    val maxPowerBhp: Double? = null,
    val powerRpm: Int? = null,
    val maxTorqueNm: Double? = null,
    val torqueRpm: Int? = null,
    val transmission: String? = null,
    val kerbWeightKg: Double? = null,
    val coolingSystem: String? = null,
    val fuelSystem: String? = null,
    val numberOfCylinders: Int? = null,
    val numberOfValves: Int? = null,
    val boreMm: Double? = null,
    val strokeMm: Double? = null,
    val compressionRatio: String? = null,
    val emissionStandard: String? = null,
    val clutchType: String? = null,
    val finalDrive: String? = null,
    val fuelTankCapacityL: Double? = null,
    val engineLayout: String? = null,
    val gearboxType: String? = null,
    val gears: Int? = null,
)

@Serializable
enum class ConfidenceLevel {
    HIGH,
    MEDIUM,
    LOW,
}

@Serializable
data class PerformanceDto(
    val id: Long,
    val zeroToSixtyMph: Double? = null,
    val zeroToHundredKmh: Double? = null,
    val topSpeedKmh: Double? = null,
    val mileageKmpl: Double? = null,
    val confidenceLevel: ConfidenceLevel? = null,
    val sourceUrl: String? = null,
)

@Serializable
data class PerformanceCurvePointDto(
    val id: Long,
    val rpm: Int,
    val torqueNm: Double? = null,
)