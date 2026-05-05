package com.luanpascoal.condohub.security.application;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.luanpascoal.condohub.security.domain.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    // A senha mestra que assina os crachás. NUNCA vaze isso em produção!
    @Value("${api.security.token.secret:condohub-segredo-123}")
    private String secret;

    public String gerarToken(Usuario usuario) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("condo-hub-api")
                    .withSubject(usuario.getUsername()) // Guardamos o e-mail no crachá
                    .withExpiresAt(gerarDataExpiracao()) // Crachá vale por 2 horas
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar o token JWT", exception);
        }
    }

    public String validarToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("condo-hub-api")
                    .build()
                    .verify(token)
                    .getSubject(); // Devolve o e-mail se o crachá for válido
        } catch (JWTVerificationException exception) {
            return ""; // Se o token for falso ou vencido, devolve vazio
        }
    }

    private Instant gerarDataExpiracao() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}