package com.victoria.flashdrop.controller

import com.victoria.flashdrop.controller.request.CreateReservationRequest
import com.victoria.flashdrop.controller.response.ReservationResponse
import com.victoria.flashdrop.service.ReservationService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/reservations")
class ReservationController(private val reservationService: ReservationService) {


    @GetMapping("/{id}")
    fun getReservation(
        @PathVariable("id") id: UUID,
        @AuthenticationPrincipal jwt: Jwt
    ): ReservationResponse {
        val userId = UUID.fromString(jwt.subject)
        return reservationService.getReservation(id)
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createReservation(
        @Valid @RequestBody request: CreateReservationRequest,
        @AuthenticationPrincipal jwt: Jwt
    ): ReservationResponse {
        val userId = UUID.fromString(jwt.subject)
        return reservationService.createReservation(request, userId)
    }

    @PostMapping("/{id}/confirm")
    fun confirmReservation(
        @PathVariable("id") id: UUID
    ): ReservationResponse {
        reservationService.confirmReservation(id)
        return reservationService.getReservation(id)
    }

    @PostMapping("/{id}/cancel")
    fun cancelReservation(
        @PathVariable("id") id: UUID
    ): ReservationResponse {
        reservationService.cancelReservation(id)
        return reservationService.getReservation(id)
    }
}