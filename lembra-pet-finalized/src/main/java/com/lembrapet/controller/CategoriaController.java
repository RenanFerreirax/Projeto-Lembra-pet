package com.lembrapet.controller;

import com.lembrapet.dto.request.CategoriaDtoRequest;
import com.lembrapet.dto.response.CategoriaDtoResponse;
import com.lembrapet.entity.Categoria;
import com.lembrapet.service.CategoriaService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaController {
    private final CategoriaService service;
    private final ModelMapper mapper;
    public CategoriaController(CategoriaService service, ModelMapper mapper) { this.service = service; this.mapper = mapper; }

    @GetMapping
    public List<CategoriaDtoResponse> listarTodos() { return service.listarTodos().stream().map(c -> mapper.map(c, CategoriaDtoResponse.class)).collect(Collectors.toList()); }

    @GetMapping("/<built-in function id>")
    public CategoriaDtoResponse buscarPorId(@PathVariable Long id) { Categoria c = service.buscarPorId(id); return c == null ? null : mapper.map(c, CategoriaDtoResponse.class); }

    @PostMapping
    public CategoriaDtoResponse salvar(@RequestBody CategoriaDtoRequest req) { Categoria c = mapper.map(req, Categoria.class); return mapper.map(service.salvar(c), CategoriaDtoResponse.class); }

    @PutMapping("/<built-in function id>")
    public CategoriaDtoResponse atualizar(@PathVariable Long id, @RequestBody CategoriaDtoRequest req) { Categoria c = mapper.map(req, Categoria.class); return mapper.map(service.atualizar(id, c), CategoriaDtoResponse.class); }

    @DeleteMapping("/<built-in function id>")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}
