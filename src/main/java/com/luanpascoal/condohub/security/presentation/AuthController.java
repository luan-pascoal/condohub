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

    // ROTA 1: CRIAR UM USUÁRIO NOVO (Agora com cargos!)
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody @Valid RegistroRequest request) {
        if (this.repository.findByLogin(request.login()) != null) {
            return ResponseEntity.badRequest().body("Erro: Esse login já existe!");
        }

        // Tritura a senha antes de salvar!
        String senhaCriptografada = passwordEncoder.encode(request.senha());

        // Agora o Usuário nasce com o perfil que enviamos no JSON
        Usuario novoUsuario = new Usuario(request.login(), senhaCriptografada, request.perfil());

        this.repository.save(novoUsuario);
        return ResponseEntity.ok("Usuário registrado com sucesso com o perfil: " + request.perfil());
    }

    // ROTA 2: FAZER LOGIN E PEGAR OS CRACHÁS
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid AuthRequest request) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(request.login(), request.senha());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        Usuario usuarioLogado = (Usuario) auth.getPrincipal();

        var accessToken = tokenService.gerarAccessToken(usuarioLogado);
        var refreshToken = tokenService.gerarRefreshToken(usuarioLogado);

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
    }

    // ROTA 3: RENOVAR A SESSÃO SEM PEDIR SENHA
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody @Valid RefreshRequest request) {
        // 1. Valida se o refresh token é verdadeiro e não expirou (nos últimos 7 dias)
        String login = tokenService.validarRefreshToken(request.refreshToken());

        if (login == null || login.isEmpty()) {
            return ResponseEntity.status(403).build(); // Se for falso ou velho, expulsa o usuário!
        }

        // 2. Acha o usuário no banco
        Usuario usuario = (Usuario) repository.findByLogin(login);

        // 3. Imprime crachás novos
        var novoAccessToken = tokenService.gerarAccessToken(usuario);
        var novoRefreshToken = tokenService.gerarRefreshToken(usuario);

        return ResponseEntity.ok(new AuthResponse(novoAccessToken, novoRefreshToken));
    }
}