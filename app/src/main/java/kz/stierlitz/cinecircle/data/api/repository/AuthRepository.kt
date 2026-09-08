package kz.stierlitz.cinecircle.data.api.repository

import jakarta.inject.Inject
import kz.stierlitz.cinecircle.data.api.RemoteDataSource
import kz.stierlitz.cinecircle.data.api.model.LoginResponse
import kz.stierlitz.cinecircle.data.api.model.PostLogin
import kz.stierlitz.cinecircle.data.api.model.PostRegister
import kz.stierlitz.cinecircle.data.api.model.RegisterResponse
import kz.stierlitz.cinecircle.utils.BaseApiResponse
import kz.stierlitz.cinecircle.utils.NetworkResult

class AuthRepository @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse() {

    suspend fun login(request: PostLogin): NetworkResult<LoginResponse> {
        return safeApiCall { remoteDataSource.login(request) }
    }

    suspend fun register(request: PostRegister): NetworkResult<RegisterResponse> {
        return safeApiCall { remoteDataSource.register(request) }
    }
}