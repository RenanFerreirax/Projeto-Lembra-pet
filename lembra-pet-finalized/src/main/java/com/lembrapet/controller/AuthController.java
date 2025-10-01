package com.lembrapet.controller;

import com.lembrapet.dto.request.UsuarioDtoRequest;
import com.lembrapet.dto.response.UsuarioDtoResponse;
import com.lembrapet.entity.Usuario;
import com.lembrapet.service.UsuarioService;
import com.lembrapet.security.JwtUtil;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final UsuarioService usuarioService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final ModelMapper mapper;

    public AuthController(UsuarioService usuarioService, AuthenticationManager authenticationManager, JwtUtil jwtUtil, ModelMapper mapper) { this.usuarioService = usuarioService; this.authenticationManager = authenticationManager; this.jwtUtil = jwtUtil; this.mapper = mapper; }

    @PostMapping("/register")
    public UsuarioDtoResponse register(@Valid @RequestBody UsuarioDtoRequest req) { Usuario u = mapper.map(req, Usuario.class); Usuario salvo = usuarioService.salvar(u); return mapper.map(salvo, UsuarioDtoResponse.class); }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioDtoRequest req) { Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getSenha())); String token = jwtUtil.generateToken(auth); return ResponseEntity.ok(Map.of("token", token)); }
}
