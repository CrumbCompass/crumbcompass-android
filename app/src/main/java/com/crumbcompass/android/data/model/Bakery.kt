package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

// MARK: - Bakery Model

data class Bakery(
    val id: Int,
    val name: String,
    val address: String,
    @SerializedName("zip_code") val zipCode: String,
    val city: String,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val description: String?,
    @SerializedName("phone_number") val phoneNumber: String?,
    val email: String?,
    val website: String?,
    @SerializedName("opening_hours") val openingHours: String?,
    @SerializedName("image_url") val imageUrl: String?,
    @SerializedName("avg_rating") val avgRating: Double?,
    @SerializedName("total_reviews") val totalReviews: Int?
)

// MARK: - Bakery Create Request

data class BakeryCreateRequest(
    val name: String,
    val address: String,
    @SerializedName("zip_code") val zipCode: String,
    val city: String,
    val description: String? = null,
    @SerializedName("phone_number") val phoneNumber: String? = null,
    val email: String? = null,
    val website: String? = null,
    @SerializedName("opening_hours") val openingHours: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null
)

// MARK: - Bakery Update Request

data class BakeryUpdateRequest(
    val name: String? = null,
    val address: String? = null,
    @SerializedName("zip_code") val zipCode: String? = null,
    val city: String? = null,
    val description: String? = null,
    @SerializedName("phone_number") val phoneNumber: String? = null,
    val email: String? = null,
    val website: String? = null,
    @SerializedName("opening_hours") val openingHours: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null
)

// MARK: - Bakery Stats

data class BakeryStats(
    @SerializedName("bakery_id") val bakeryId: Int,
    @SerializedName("avg_rating") val avgRating: Double?,
    @SerializedName("total_reviews") val totalReviews: Int,
    @SerializedName("rating_distribution") val ratingDistribution: Map<String, Int>
)

// MARK: - Paginated Bakery Response

data class PaginatedBakeriesResponse(
    val items: List<Bakery>,
    val total: Int,
    val page: Int,
    val limit: Int,
    val pages: Int
)
