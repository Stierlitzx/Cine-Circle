package kz.stierlitz.cinecircle.data.api

import kz.stierlitz.cinecircle.data.api.model.LoginResponse
import kz.stierlitz.cinecircle.data.api.model.PostLogin
import kz.stierlitz.cinecircle.data.api.model.PostRegister
import kz.stierlitz.cinecircle.data.api.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("/api/v1/auth/login")
    suspend fun login(
        @Body request: PostLogin
    ): Response<LoginResponse>

    @POST("/api/v1/auth/register")
    suspend fun register(
        @Body request: PostRegister
    ): Response<RegisterResponse>
}