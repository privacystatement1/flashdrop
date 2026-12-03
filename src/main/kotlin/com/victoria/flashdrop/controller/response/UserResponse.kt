package com.victoria.flashdrop.controller.response

import java.time.Instant
import java.util.UUID

data class UserResponse(
    val id: UUID,
    val email: String,
    val createdAt: Instant,
)