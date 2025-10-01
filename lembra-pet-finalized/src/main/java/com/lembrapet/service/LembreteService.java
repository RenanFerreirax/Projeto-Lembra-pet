package com.lembrapet.service;

import com.lembrapet.entity.Lembrete;
import com.lembrapet.repository.LembreteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LembreteService {
    private final LembreteRepository repository;
    public LembreteService(LembreteRepository repository) { this.repository = repository; }
    public List<Lembrete> listarTodos() { return repository.findAll(); }
    public Lembrete buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Lembrete salvar(Lembrete l) { return repository.save(l); }
    public Lembrete atualizar(Long id, Lembrete atualizado) { Lembrete ex = buscarPorId(id); if (ex != null) { ex.setTitulo(atualizado.getTitulo()); ex.setDescricao(atualizado.getDescricao()); ex.setDataHora(atualizado.getDataHora()); ex.setStatus(atualizado.getStatus()); ex.setCategoria(atualizado.getCategoria()); ex.setUsuario(atualizado.getUsuario()); return repository.save(ex); } return null; }
    public void deletar(Long id) { repository.deleteById(id); }
}
