package com.lembrapet.service;

import com.lembrapet.entity.Categoria;
import com.lembrapet.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;
    public CategoriaService(CategoriaRepository repository) { this.repository = repository; }
    public List<Categoria> listarTodos() { return repository.findAll(); }
    public Categoria buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Categoria salvar(Categoria c) { return repository.save(c); }
    public Categoria atualizar(Long id, Categoria atualizado) { Categoria ex = buscarPorId(id); if (ex != null) { ex.setNome(atualizado.getNome()); ex.setDescricao(atualizado.getDescricao()); return repository.save(ex); } return null; }
    public void deletar(Long id) { repository.deleteById(id); }
}
