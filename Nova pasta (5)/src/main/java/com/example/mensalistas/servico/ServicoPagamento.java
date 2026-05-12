package com.example.mensalistas.servico;

import com.example.mensalistas.modelo.Pagamento;
import com.example.mensalistas.repositorio.RepositorioPagamento;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoPagamento {

    private final RepositorioPagamento repositorio;

    public ServicoPagamento(RepositorioPagamento repositorio) {
        this.repositorio = repositorio;
    }

    public List<Pagamento> buscarTodos() {
        return repositorio.findAll();
    }

    public Optional<Pagamento> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    public List<Pagamento> buscarPorJogadorCodJogador(Long codJogador) {
        return repositorio.buscarPorJogadorCodJogador(codJogador);
    }

    public Pagamento salvar(Pagamento pagamento) {
        return repositorio.save(pagamento);
    }

    public void excluirPorId(Long id) {
        repositorio.deleteById(id);
    }
}
