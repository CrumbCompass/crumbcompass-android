package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

// MARK: - Category Model

data class Category(
    val id: Int,
    val name: String,
    val description: String?,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val subcategories: List<Subcategory>?
)

// MARK: - Subcategory Model

data class Subcategory(
    val id: Int,
    @SerializedName("category_id") val categoryId: Int,
    val name: String,
    val description: String?,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("updated_at") val updatedAt: Date?,
    val category: Category?
)

// MARK: - Category Create Request

data class CategoryCreateRequest(
    val name: String,
    val description: String? = null
)

// MARK: - Subcategory Create Request

data class SubcategoryCreateRequest(
    @SerializedName("category_id") val categoryId: Int,
    val name: String,
    val description: String? = null
)

// MARK: - Category Update Request

data class CategoryUpdateRequest(
    val name: String? = null,
    val description: String? = null
)
