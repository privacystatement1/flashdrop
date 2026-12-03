package com.victoria.flashdrop.controller.request

import jakarta.validation.constraints.NotBlank

data class UserRequest(
    @field:NotBlank
    val email: String,

    @field:NotBlank
    val password: String
)