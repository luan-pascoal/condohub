package com.luanpascoal.condohub.security.infrastructure;

import com.luanpascoal.condohub.security.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    // Método especial que o Spring Security vai usar para achar o login
    UserDetails findByLogin(String login);
}