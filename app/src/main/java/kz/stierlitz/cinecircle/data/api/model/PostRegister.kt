package kz.stierlitz.cinecircle.data.api.model

import kotlinx.serialization.SerialName

data class PostRegister (
    @SerialName("email")
    val email: String,
    @SerialName("username")
    val username: String,
    @SerialName("password")
    val password: String
)