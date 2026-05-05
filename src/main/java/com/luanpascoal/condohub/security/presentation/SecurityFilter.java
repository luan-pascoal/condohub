package com.luanpascoal.condohub.security.presentation;

import com.luanpascoal.condohub.security.application.TokenService;
import com.luanpascoal.condohub.security.infrastructure.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;

    public SecurityFilter(TokenService tokenService, UsuarioRepository usuarioRepository) {
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. Pega o token do cabeçalho da requisição
        var token = this.recuperarToken(request);

        if (token != null) {
            // 2. Valida o token e pega o email (login) que está guardado dentro dele
            var login = tokenService.validarAccessToken(token);

            // 3. Se o token for verdadeiro, busca o usuário no banco
            UserDetails usuario = usuarioRepository.findByLogin(login);

            if (usuario != null) {
                // 4. Força o Spring Security a reconhecer que esse usuário está logado
                var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 5. Manda a requisição seguir o fluxo normal dela
        filterChain.doFilter(request, response);
    }

    // Método auxiliar para limpar a palavra "Bearer " que sempre vem antes do token
    private String recuperarToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if (authHeader == null) return null;
        return authHeader.replace("Bearer ", "");
    }
}