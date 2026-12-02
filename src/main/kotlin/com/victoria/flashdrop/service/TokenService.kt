package com.victoria.flashdrop.service

import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.stereotype.Service
import java.time.Clock
import java.util.UUID


@Service
class TokenService(
    private val jwtEncoder: JwtEncoder,
    private val clock: Clock
) {
    fun issueToken(userId: UUID): String {
        val now = clock.instant()

        val claims = JwtClaimsSet.builder()
            .issuer("flashdrop")
            .subject(userId.toString())
            .audience(listOf("flashdrop-api"))
            .issuedAt(now)
            .expiresAt(now.plusSeconds(900))
            .build()

        val header = JwsHeader
            .with(MacAlgorithm.HS256)
            .build()

        return jwtEncoder.encode(
            JwtEncoderParameters.from(header, claims)
        ).tokenValue
    }
}
