package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

// MARK: - Bakery Review Model

data class BakeryReview(
    val id: Int,
    @SerializedName("bakery_id") val bakeryId: Int,
    @SerializedName("user_id") val userId: Int?,
    val rating: Int,
    val comment: String?,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val user: User?,
    val bakery: Bakery?
)

// MARK: - Product Review Model

data class ProductReview(
    val id: Int,
    @SerializedName("product_id") val productId: Int,
    @SerializedName("user_id") val userId: Int?,
    val rating: Int,
    val comment: String?,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val user: User?,
    val product: Product?
)

// MARK: - Review Create Requests

data class BakeryReviewCreateRequest(
    @SerializedName("bakery_id") val bakeryId: Int,
    val rating: Int,
    val comment: String? = null
)

data class ProductReviewCreateRequest(
    @SerializedName("product_id") val productId: Int,
    val rating: Int,
    val comment: String? = null
)

// MARK: - Review Update Request

data class ReviewUpdateRequest(
    val rating: Int? = null,
    val comment: String? = null
)

// MARK: - Paginated Review Responses

data class PaginatedBakeryReviewsResponse(
    val items: List<BakeryReview>,
    val total: Int,
    val page: Int,
    val limit: Int,
    val pages: Int
)

data class PaginatedProductReviewsResponse(
    val items: List<ProductReview>,
    val total: Int,
    val page: Int,
    val limit: Int,
    val pages: Int
)
