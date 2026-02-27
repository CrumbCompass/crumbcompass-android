package com.crumbcompass.android.data.model

import com.google.gson.annotations.SerializedName

// MARK: - Login Request

data class LoginRequest(
    val email: String,
    val password: String
)

// MARK: - Register Request

data class RegisterRequest(
    val email: String,
    val password: String,
    val username: String
)

// MARK: - Auth Response

data class AuthResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("refresh_token") val refreshToken: String,
    @SerializedName("expires_in") val expiresIn: Int,
    @SerializedName("token_type") val tokenType: String,
    val user: User
)

// MARK: - Refresh Token Request

data class RefreshTokenRequest(
    @SerializedName("refresh_token") val refreshToken: String
)
