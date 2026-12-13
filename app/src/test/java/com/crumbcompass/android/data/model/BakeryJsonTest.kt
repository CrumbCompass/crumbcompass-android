package com.crumbcompass.android.data.model

import com.crumbcompass.android.di.NetworkModule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The app's Gson setup maps backend JSON (snake_case) onto the Kotlin models. */
class BakeryJsonTest {

    private val gson = NetworkModule.provideGson()

    @Test
    fun parsesBakeryFromApiJson() {
        val json = """
            {
              "id": 7,
              "name": "Andersen Bakery",
              "address": "Bernstorffsgade 5",
              "zip_code": "1577",
              "city": "København",
              "created_at": "2026-12-01T09:30:00",
              "updated_at": null,
              "avg_rating": 4.5,
              "total_reviews": 12
            }
        """.trimIndent()

        val bakery = gson.fromJson(json, Bakery::class.java)

        assertEquals(7, bakery.id)
        assertEquals("1577", bakery.zipCode)
        assertEquals(4.5, bakery.avgRating!!, 0.0)
        assertEquals(12, bakery.totalReviews)
        assertNull(bakery.updatedAt)
        assertNull(bakery.website)
    }

    @Test
    fun writesSnakeCaseFieldsForCreateRequest() {
        val body = gson.toJsonTree(
            BakeryCreateRequest(name = "Hart", address = "Gl. Kongevej 109", zipCode = "1850", city = "Frederiksberg"),
        ).asJsonObject

        assertEquals("1850", body.get("zip_code").asString)
        assertEquals(false, body.has("zipCode"))
    }
}
