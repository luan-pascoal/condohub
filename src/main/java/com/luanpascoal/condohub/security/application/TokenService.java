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

    @Value("${api.security.token.secret:condohub-segredo-123}")
    private String secret;

    // Gera o token de acesso normal (Dura 2 horas)
    public String gerarAccessToken(Usuario usuario) {
        return criarTokenInterno(usuario, 2, "access");
    }

    // Gera o token de renovação (Dura 7 dias)
    public String gerarRefreshToken(Usuario usuario) {
        return criarTokenInterno(usuario, 168, "refresh"); // 7 dias = 168 horas
    }

    // Valida o Access Token na portaria do sistema
    public String validarAccessToken(String token) {
        return validarTokenInterno(token, "access");
    }

    // Valida o Refresh Token na rota de renovação
    public String validarRefreshToken(String token) {
        return validarTokenInterno(token, "refresh");
    }

    // --- MÉTODOS PRIVADOS (A engrenagem do sistema) ---

    private String criarTokenInterno(Usuario usuario, int horas, String tipo) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("condo-hub-api")
                    .withSubject(usuario.getUsername())
                    .withClaim("tipo", tipo) // CARIMBO DE SEGURANÇA!
                    .withExpiresAt(LocalDateTime.now().plusHours(horas).toInstant(ZoneOffset.of("-03:00")))
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar o token JWT", exception);
        }
    }

    private String validarTokenInterno(String token, String tipoEsperado) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            var jwt = JWT.require(algorithm)
                    .withIssuer("condo-hub-api")
                    .withClaim("tipo", tipoEsperado) // Só aceita se o carimbo for o certo!
                    .build()
                    .verify(token);
            return jwt.getSubject();
        } catch (JWTVerificationException exception) {
            return "";
        }
    }
}