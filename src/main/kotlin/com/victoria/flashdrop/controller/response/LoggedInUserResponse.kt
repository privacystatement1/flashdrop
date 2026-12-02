package com.victoria.flashdrop.controller.response

data class LoggedInUserResponse(
    val accessToken: String,
    val tokenType: String,
    val expiresIn: Int,
)