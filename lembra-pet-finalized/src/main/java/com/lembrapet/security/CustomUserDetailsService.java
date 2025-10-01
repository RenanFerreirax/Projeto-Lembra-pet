package com.lembrapet.security;

import com.lembrapet.entity.Usuario;
import com.lembrapet.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UsuarioRepository repository;
    public CustomUserDetailsService(UsuarioRepository repository) { this.repository = repository; }
    @Override
    public UserDetails loadUserByUsername(String username) { Usuario u = repository.findByEmail(username).orElseThrow(() -> new RuntimeException("Usuário não encontrado")); return User.withUsername(u.getEmail()).password(u.getSenha()).authorities("USER").build(); }
}
