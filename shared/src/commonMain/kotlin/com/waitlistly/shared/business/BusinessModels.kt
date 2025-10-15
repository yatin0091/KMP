package com.waitlistly.shared.business

import kotlinx.serialization.Serializable

@Serializable
data class Business(
    val id: String,
    val name: String,
    val locations: List<Location>,
)

@Serializable
data class Location(
    val id: String,
    val name: String,
    val timezone: String,
    val hours: List<Hours>,
)

@Serializable
data class Hours(
    val dayOfWeek: Int,
    val opensAt: String,
    val closesAt: String,
)
