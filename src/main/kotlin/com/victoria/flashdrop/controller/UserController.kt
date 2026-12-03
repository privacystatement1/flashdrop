package com.victoria.flashdrop.controller

import com.victoria.flashdrop.controller.request.UserRequest
import com.victoria.flashdrop.controller.response.LoggedInUserResponse
import com.victoria.flashdrop.controller.response.UserResponse
import com.victoria.flashdrop.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(private val userService: UserService) {

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    fun createUser(
        @Valid @RequestBody request: UserRequest
    ): UserResponse {
        return userService.createUser(request)
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    fun loginUser(
        @Valid @RequestBody request: UserRequest
    ): LoggedInUserResponse? {
        return userService.loginUser(request)
    }


}