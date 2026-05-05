package com.luanpascoal.condohub.security.presentation;

import com.luanpascoal.condohub.security.application.TokenService;
import com.luanpascoal.condohub.security.domain.Usuario;
import com.luanpascoal.condohub.security.infrastructure.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository repository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder; // A nossa máquina de triturar senhas!

    public AuthController(AuthenticationManager authenticationManager, UsuarioRepository repository, TokenService tokenService, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.repository = repository;
        this.tokenService = tokenService;
        this.passwordEncoder = passwordEncoder;
    }

    // ROTA 1: CRIAR UM USUÁRIO NOVO (Criptografando a senha)
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody @Valid AuthRequest request) {
        if (this.repository.findByLogin(request.login()) != null) {
            return ResponseEntity.badRequest().body("Erro: Esse login já existe!");
        }

        // Tritura a senha antes de salvar!
        String senhaCriptografada = passwordEncoder.encode(request.senha());
        Usuario novoUsuario = new Usuario(request.login(), senhaCriptografada);

        this.repository.save(novoUsuario);
        return ResponseEntity.ok("Usuário registrado com sucesso!");
    }

    // ROTA 2: FAZER LOGIN E PEGAR O CRACHÁ (Token JWT)
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid AuthRequest request) {
        // O Spring Security faz a mágica de comparar a senha digitada com a criptografada no banco
        var usernamePassword = new UsernamePasswordAuthenticationToken(request.login(), request.senha());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        // Se a senha estiver certa, ele gera o Token JWT
        var token = tokenService.gerarToken((Usuario) auth.getPrincipal());

        return ResponseEntity.ok(new AuthResponse(token)); // Devolve o token para a tela!
    }
}