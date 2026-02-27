package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName
import java.util.Date

// MARK: - User Model

data class User(
    val id: Int,
    val email: String,
    val username: String,
    @SerializedName("created_at") val createdAt: Date,
    @SerializedName("is_active") val isActive: Boolean,
    @SerializedName("is_admin") val isAdmin: Boolean,
    @SerializedName("supabase_id") val supabaseId: String?
)

// MARK: - User Update Request

data class UserUpdateRequest(
    val username: String? = null,
    val email: String? = null
)

// MARK: - Change Password Request

data class ChangePasswordRequest(
    @SerializedName("current_password") val currentPassword: String,
    @SerializedName("new_password") val newPassword: String
)
