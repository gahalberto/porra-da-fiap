package com.wtc.sprint1.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CampaignTemplate(
    val type: String,
    val title: String,
    val body: String,
    val image: String? = null,
    val actions: List<CampaignAction> = emptyList()
)

@Serializable
data class CampaignAction(
    val type: String,
    val label: String,
    val url: String
)
