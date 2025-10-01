package com.lembrapet.controller;

import com.lembrapet.dto.request.UsuarioDtoRequest;
import com.lembrapet.dto.response.UsuarioDtoResponse;
import com.lembrapet.entity.Usuario;
import com.lembrapet.service.UsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioService service;
    private final ModelMapper mapper;
    public UsuarioController(UsuarioService service, ModelMapper mapper) { this.service = service; this.mapper = mapper; }

    @GetMapping
    public List<UsuarioDtoResponse> listarTodos() { return service.listarTodos().stream().map(u -> mapper.map(u, UsuarioDtoResponse.class)).collect(Collectors.toList()); }

    @GetMapping("/<built-in function id>")
    public UsuarioDtoResponse buscarPorId(@PathVariable Long id) { Usuario u = service.buscarPorId(id); return u == null ? null : mapper.map(u, UsuarioDtoResponse.class); }

    @PostMapping
    public UsuarioDtoResponse salvar(@Valid @RequestBody UsuarioDtoRequest req) { Usuario u = mapper.map(req, Usuario.class); return mapper.map(service.salvar(u), UsuarioDtoResponse.class); }

    @PutMapping("/<built-in function id>")
    public UsuarioDtoResponse atualizar(@PathVariable Long id, @RequestBody UsuarioDtoRequest req) { Usuario u = mapper.map(req, Usuario.class); return mapper.map(service.atualizar(id, u), UsuarioDtoResponse.class); }

    @DeleteMapping("/<built-in function id>")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}
