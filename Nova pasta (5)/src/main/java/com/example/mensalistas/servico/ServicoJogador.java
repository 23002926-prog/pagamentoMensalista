package com.example.mensalistas.servico;

import com.example.mensalistas.modelo.Jogador;
import com.example.mensalistas.repositorio.RepositorioJogador;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoJogador {

    private final RepositorioJogador repositorio;

    public ServicoJogador(RepositorioJogador repositorio) {
        this.repositorio = repositorio;
    }

    public List<Jogador> buscarTodos() {
        return repositorio.findAll();
    }

    public Optional<Jogador> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    public Jogador salvar(Jogador jogador) {
        return repositorio.save(jogador);
    }

    public void excluirPorId(Long id) {
        repositorio.deleteById(id);
    }
}
