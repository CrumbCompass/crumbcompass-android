package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

// MARK: - Product Model

data class Product(
    val id: Int,
    @SerializedName("bakery_id") val bakeryId: Int,
    @SerializedName("category_id") val categoryId: Int,
    @SerializedName("subcategory_id") val subcategoryId: Int?,
    val name: String,
    val price: Double,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val description: String?,
    @SerializedName("image_url") val imageUrl: String?,
    @SerializedName("is_available") val isAvailable: Boolean,
    @SerializedName("avg_rating") val avgRating: Double?,
    @SerializedName("total_reviews") val totalReviews: Int?,
    val bakery: Bakery?,
    val category: Category?,
    val subcategory: Subcategory?
)

// MARK: - Product Create Request

data class ProductCreateRequest(
    @SerializedName("bakery_id") val bakeryId: Int,
    @SerializedName("category_id") val categoryId: Int,
    @SerializedName("subcategory_id") val subcategoryId: Int?,
    val name: String,
    val price: Double,
    val description: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("is_available") val isAvailable: Boolean = true
)

// MARK: - Product Update Request

data class ProductUpdateRequest(
    val name: String? = null,
    val price: Double? = null,
    val description: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("is_available") val isAvailable: Boolean? = null,
    @SerializedName("category_id") val categoryId: Int? = null,
    @SerializedName("subcategory_id") val subcategoryId: Int? = null
)

// MARK: - Product Stats

data class ProductStats(
    @SerializedName("product_id") val productId: Int,
    @SerializedName("avg_rating") val avgRating: Double?,
    @SerializedName("total_reviews") val totalReviews: Int,
    @SerializedName("rating_distribution") val ratingDistribution: Map<String, Int>
)

// MARK: - Paginated Product Response

data class PaginatedProductsResponse(
    val items: List<Product>,
    val total: Int,
    val page: Int,
    val limit: Int,
    val pages: Int
)
