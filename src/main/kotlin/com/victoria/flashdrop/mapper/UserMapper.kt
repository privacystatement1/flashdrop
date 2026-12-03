package com.victoria.flashdrop.mapper

import com.victoria.flashdrop.controller.response.UserResponse
import com.victoria.flashdrop.model.User


fun User.toResponse(): UserResponse =
    UserResponse(
        id = id,
        email = email,
        createdAt = checkNotNull(createdAt) {
            "Event createdAt has not been loaded"
        }
    )