package com.crumbcompass.android.data.remote

import com.crumbcompass.android.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // MARK: - Authentication

    @POST("/api/v1/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("/api/v1/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("/api/v1/auth/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<AuthResponse>

    @GET("/api/v1/auth/profile")
    suspend fun getProfile(): Response<User>

    // MARK: - Bakeries

    @GET("/api/v1/bakeries/")
    suspend fun getBakeries(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("search") search: String? = null,
        @Query("city") city: String? = null,
        @Query("zip_code") zipCode: String? = null
    ): Response<PaginatedBakeriesResponse>

    @GET("/api/v1/bakeries/top")
    suspend fun getTopBakeries(@Query("limit") limit: Int = 10): Response<List<Bakery>>

    @GET("/api/v1/bakeries/{id}")
    suspend fun getBakery(@Path("id") id: Int): Response<Bakery>

    @GET("/api/v1/bakeries/{id}/stats")
    suspend fun getBakeryStats(@Path("id") id: Int): Response<BakeryStats>

    @POST("/api/v1/bakeries/")
    suspend fun createBakery(@Body request: BakeryCreateRequest): Response<Bakery>

    @PATCH("/api/v1/bakeries/{id}")
    suspend fun updateBakery(
        @Path("id") id: Int,
        @Body request: BakeryUpdateRequest
    ): Response<Bakery>

    @DELETE("/api/v1/bakeries/{id}")
    suspend fun deleteBakery(@Path("id") id: Int): Response<Unit>

    // MARK: - Products

    @GET("/api/v1/products/")
    suspend fun getProducts(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedProductsResponse>

    @GET("/api/v1/products/top")
    suspend fun getTopProducts(@Query("limit") limit: Int = 10): Response<List<Product>>

    @GET("/api/v1/products/{id}")
    suspend fun getProduct(@Path("id") id: Int): Response<Product>

    @GET("/api/v1/products/bakery/{bakery_id}")
    suspend fun getProductsByBakery(
        @Path("bakery_id") bakeryId: Int,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedProductsResponse>

    @POST("/api/v1/products/")
    suspend fun createProduct(@Body request: ProductCreateRequest): Response<Product>

    @PATCH("/api/v1/products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body request: ProductUpdateRequest
    ): Response<Product>

    @DELETE("/api/v1/products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): Response<Unit>

    // MARK: - Reviews

    @GET("/api/v1/reviews/bakery")
    suspend fun getBakeryReviews(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedBakeryReviewsResponse>

    @GET("/api/v1/reviews/bakery/bakery/{bakery_id}")
    suspend fun getBakeryReviewsByBakery(
        @Path("bakery_id") bakeryId: Int,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedBakeryReviewsResponse>

    @POST("/api/v1/reviews/bakery")
    suspend fun createBakeryReview(@Body request: BakeryReviewCreateRequest): Response<BakeryReview>

    @PATCH("/api/v1/reviews/bakery/{id}")
    suspend fun updateBakeryReview(
        @Path("id") id: Int,
        @Body request: ReviewUpdateRequest
    ): Response<BakeryReview>

    @DELETE("/api/v1/reviews/bakery/{id}")
    suspend fun deleteBakeryReview(@Path("id") id: Int): Response<Unit>

    @GET("/api/v1/reviews/product")
    suspend fun getProductReviews(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedProductReviewsResponse>

    @POST("/api/v1/reviews/product")
    suspend fun createProductReview(@Body request: ProductReviewCreateRequest): Response<ProductReview>

    @PATCH("/api/v1/reviews/product/{id}")
    suspend fun updateProductReview(
        @Path("id") id: Int,
        @Body request: ReviewUpdateRequest
    ): Response<ProductReview>

    @DELETE("/api/v1/reviews/product/{id}")
    suspend fun deleteProductReview(@Path("id") id: Int): Response<Unit>

    // MARK: - Categories

    @GET("/api/v1/categories/")
    suspend fun getCategories(): Response<List<Category>>

    @GET("/api/v1/categories/{id}")
    suspend fun getCategory(@Path("id") id: Int): Response<Category>

    @GET("/api/v1/categories/{id}/subcategories")
    suspend fun getSubcategories(@Path("id") categoryId: Int): Response<List<Subcategory>>

    // MARK: - Users

    @GET("/api/v1/users/{id}")
    suspend fun getUser(@Path("id") id: Int): Response<User>

    @PATCH("/api/v1/users/{id}")
    suspend fun updateUser(
        @Path("id") id: Int,
        @Body request: UserUpdateRequest
    ): Response<User>

    @DELETE("/api/v1/users/{id}")
    suspend fun deleteUser(@Path("id") id: Int): Response<Unit>

    @POST("/api/v1/users/{id}/change-password")
    suspend fun changePassword(
        @Path("id") id: Int,
        @Body request: ChangePasswordRequest
    ): Response<Unit>
}
