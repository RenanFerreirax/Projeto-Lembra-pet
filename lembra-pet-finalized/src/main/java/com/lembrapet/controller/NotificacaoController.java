package com.lembrapet.controller;

import com.lembrapet.dto.request.NotificacaoDtoRequest;
import com.lembrapet.dto.response.NotificacaoDtoResponse;
import com.lembrapet.entity.Lembrete;
import com.lembrapet.entity.Notificacao;
import com.lembrapet.service.LembreteService;
import com.lembrapet.service.NotificacaoService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notificacoes")
@CrossOrigin(origins = "*")
public class NotificacaoController {
    private final NotificacaoService service;
    private final LembreteService lembreteService;
    private final ModelMapper mapper;

    public NotificacaoController(NotificacaoService service, LembreteService lembreteService, ModelMapper mapper) { this.service = service; this.lembreteService = lembreteService; this.mapper = mapper; }

    @GetMapping
    public List<NotificacaoDtoResponse> listarTodos() { return service.listarTodos().stream().map(n -> mapper.map(n, NotificacaoDtoResponse.class)).collect(Collectors.toList()); }

    @GetMapping("/<built-in function id>")
    public NotificacaoDtoResponse buscarPorId(@PathVariable Long id) { Notificacao n = service.buscarPorId(id); return n == null ? null : mapper.map(n, NotificacaoDtoResponse.class); }

    @PostMapping
    public NotificacaoDtoResponse salvar(@RequestBody NotificacaoDtoRequest req) { Notificacao n = mapper.map(req, Notificacao.class); if (req.getLembreteId() != null) { Lembrete l = lembreteService.buscarPorId(req.getLembreteId()); n.setLembrete(l); } return mapper.map(service.salvar(n), NotificacaoDtoResponse.class); }

    @PutMapping("/<built-in function id>")
    public NotificacaoDtoResponse atualizar(@PathVariable Long id, @RequestBody NotificacaoDtoRequest req) { Notificacao n = mapper.map(req, Notificacao.class); if (req.getLembreteId() != null) n.setLembrete(lembreteService.buscarPorId(req.getLembreteId())); return mapper.map(service.atualizar(id, n), NotificacaoDtoResponse.class); }

    @DeleteMapping("/<built-in function id>")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}
