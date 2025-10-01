package com.lembrapet.service;

import com.lembrapet.entity.Notificacao;
import com.lembrapet.repository.NotificacaoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificacaoService {
    private final NotificacaoRepository repository;
    public NotificacaoService(NotificacaoRepository repository) { this.repository = repository; }
    public List<Notificacao> listarTodos() { return repository.findAll(); }
    public Notificacao buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Notificacao salvar(Notificacao n) { return repository.save(n); }
    public Notificacao atualizar(Long id, Notificacao atualizado) { Notificacao ex = buscarPorId(id); if (ex != null) { ex.setMensagem(atualizado.getMensagem()); ex.setTipo(atualizado.getTipo()); ex.setDataEnvio(atualizado.getDataEnvio()); ex.setStatus(atualizado.getStatus()); ex.setLembrete(atualizado.getLembrete()); return repository.save(ex); } return null; }
    public void deletar(Long id) { repository.deleteById(id); }
}
