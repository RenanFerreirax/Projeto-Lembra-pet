package com.lembrapet.service;

import com.lembrapet.entity.Usuario;
import com.lembrapet.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) { this.repository = repository; this.passwordEncoder = passwordEncoder; }

    public List<Usuario> listarTodos() { return repository.findAll(); }
    public Usuario buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Optional<Usuario> buscarPorEmail(String email) { return repository.findByEmail(email); }

    public Usuario salvar(Usuario usuario) { usuario.setSenha(passwordEncoder.encode(usuario.getSenha())); return repository.save(usuario); }

    public Usuario atualizar(Long id, Usuario atualizado) { Usuario ex = buscarPorId(id); if (ex != null) { ex.setNome(atualizado.getNome()); ex.setEmail(atualizado.getEmail()); if (atualizado.getSenha() != null && !atualizado.getSenha().isEmpty()) { ex.setSenha(passwordEncoder.encode(atualizado.getSenha())); } ex.setTelefone(atualizado.getTelefone()); return repository.save(ex); } return null; }

    public void deletar(Long id) { repository.deleteById(id); }
}
