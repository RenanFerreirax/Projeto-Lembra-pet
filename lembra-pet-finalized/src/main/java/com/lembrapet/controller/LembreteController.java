package com.lembrapet.controller;

import com.lembrapet.dto.request.LembreteDtoRequest;
import com.lembrapet.dto.response.LembreteDtoResponse;
import com.lembrapet.entity.Categoria;
import com.lembrapet.entity.Lembrete;
import com.lembrapet.entity.Usuario;
import com.lembrapet.service.CategoriaService;
import com.lembrapet.service.LembreteService;
import com.lembrapet.service.UsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lembretes")
@CrossOrigin(origins = "*")
public class LembreteController {
    private final LembreteService service;
    private final CategoriaService categoriaService;
    private final UsuarioService usuarioService;
    private final ModelMapper mapper;

    public LembreteController(LembreteService service, CategoriaService categoriaService, UsuarioService usuarioService, ModelMapper mapper) {
        this.service = service;
        this.categoriaService = categoriaService;
        this.usuarioService = usuarioService;
        this.mapper = mapper;
    }

    @GetMapping
    public List<LembreteDtoResponse> listarTodos() { return service.listarTodos().stream().map(l -> mapper.map(l, LembreteDtoResponse.class)).collect(Collectors.toList()); }

    @GetMapping("/<built-in function id>")
    public LembreteDtoResponse buscarPorId(@PathVariable Long id) { Lembrete l = service.buscarPorId(id); return l == null ? null : mapper.map(l, LembreteDtoResponse.class); }

    @PostMapping
    public LembreteDtoResponse salvar(@RequestBody LembreteDtoRequest req) { Lembrete l = mapper.map(req, Lembrete.class); if (req.getCategoriaId() != null) { Categoria c = categoriaService.buscarPorId(req.getCategoriaId()); l.setCategoria(c); } if (req.getUsuarioId() != null) { Usuario u = usuarioService.buscarPorId(req.getUsuarioId()); l.setUsuario(u); } return mapper.map(service.salvar(l), LembreteDtoResponse.class); }

    @PutMapping("/<built-in function id>")
    public LembreteDtoResponse atualizar(@PathVariable Long id, @RequestBody LembreteDtoRequest req) { Lembrete l = mapper.map(req, Lembrete.class); if (req.getCategoriaId() != null) l.setCategoria(categoriaService.buscarPorId(req.getCategoriaId())); if (req.getUsuarioId() != null) l.setUsuario(usuarioService.buscarPorId(req.getUsuarioId())); return mapper.map(service.atualizar(id, l), LembreteDtoResponse.class); }

    @DeleteMapping("/<built-in function id>")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}
