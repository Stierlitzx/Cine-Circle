package kz.stierlitz.cinecircle.domain.usecases

import jakarta.inject.Inject
import kz.stierlitz.cinecircle.data.api.model.PostLogin
import kz.stierlitz.cinecircle.data.api.repository.AuthRepository

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend fun invoke(request: PostLogin) = authRepository.login(request)
}