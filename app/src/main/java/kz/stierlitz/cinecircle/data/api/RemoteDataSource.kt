package kz.stierlitz.cinecircle.data.api

import kz.stierlitz.cinecircle.data.api.model.PostLogin
import kz.stierlitz.cinecircle.data.api.model.PostRegister
import javax.inject.Inject

class RemoteDataSource @Inject constructor(private val authApi: AuthApi) {

    suspend fun login(request: PostLogin) = authApi.login(request)
    suspend fun register(request: PostRegister) = authApi.register(request)
}



