package kz.stierlitz.cinecircle.domain.usecases

import android.service.autofill.SaveRequest
import kz.stierlitz.cinecircle.data.api.model.PostRegister
import kz.stierlitz.cinecircle.data.api.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend fun invoke(request: PostRegister) = authRepository.register(request)
}