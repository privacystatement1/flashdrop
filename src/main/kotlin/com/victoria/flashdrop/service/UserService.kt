package com.victoria.flashdrop.service

import com.victoria.flashdrop.controller.request.UserRequest
import com.victoria.flashdrop.controller.response.LoggedInUserResponse
import com.victoria.flashdrop.controller.response.UserResponse
import com.victoria.flashdrop.mapper.toResponse
import com.victoria.flashdrop.model.User
import com.victoria.flashdrop.model.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val tokenService: TokenService,
) {

    fun createUser(request: UserRequest) : UserResponse {

        val existingUserWithEmail = userRepository.findByEmailIgnoreCase(request.email)

        if (existingUserWithEmail != null) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "User with email already exists"
            )
        }

        val passwordHash = passwordEncoder.encode(request.password)
            ?: throw ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Failed to encode password"
            )

        val user = userRepository.save(
            User(
                email = request.email,
                passwordHash = passwordHash
            )
        )
        return user.toResponse()
    }

    fun loginUser(request: UserRequest): LoggedInUserResponse? {
        val email = request.email.trim().lowercase()

        val user = userRepository.findByEmailIgnoreCase(email)

        val isPasswordValid = passwordEncoder.matches(
            request.password,
            user?.passwordHash
        )
        if (isPasswordValid && user != null) {
            return LoggedInUserResponse(
                accessToken = tokenService.issueToken(user.id),
                tokenType = "Bearer",
                expiresIn = 900
            )
        }

        return null
    }
}