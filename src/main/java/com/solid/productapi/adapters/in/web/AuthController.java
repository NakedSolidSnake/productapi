package com.solid.productapi.adapters.in.web;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtEncoder jwtEncoder;
    private final UserCredentials operator;
    private final UserCredentials client;

    public AuthController(
            final JwtEncoder jwtEncoder,
            @Value("${app.security.operator.username}")
            final String operatorUsername,
            @Value("${app.security.operator.password}")
            final String operatorPassword,
            @Value("${app.security.client.username}")
            final String clientUsername,
            @Value("${app.security.client.password}")
            final String clientPassword) {
        this.jwtEncoder = jwtEncoder;
        this.operator = new UserCredentials(operatorUsername, operatorPassword, "OPERATOR");
        this.client = new UserCredentials(clientUsername, clientPassword, "CLIENT");
    }

    @PostMapping("/token")
    public ResponseEntity<TokenResponse> token(@Valid @RequestBody final LoginRequest request) {
        final UserCredentials user = findUser(request.username(), request.password());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        final Instant issuedAt = Instant.now();
        final JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("productapi")
                .subject(user.username())
                .claim("roles", List.of(user.role()))
                .issuedAt(issuedAt)
                .expiresAt(issuedAt.plus(1, ChronoUnit.HOURS))
                .build();

        final String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
        return ResponseEntity.ok(new TokenResponse(token, "Bearer", 3600));
    }

    private UserCredentials findUser(final String username, final String password) {
        if (Objects.equals(operator.username(), username)
                && Objects.equals(operator.password(), password)) {
            return operator;
        }
        if (Objects.equals(client.username(), username)
                && Objects.equals(client.password(), password)) {
            return client;
        }
        return null;
    }

    public record LoginRequest(
            @NotBlank(message = "username is required") String username,
            @NotBlank(message = "password is required") String password) {
    }

    public record TokenResponse(String accessToken, String tokenType, long expiresIn) {
    }

    private record UserCredentials(String username, String password, String role) {
    }
}
