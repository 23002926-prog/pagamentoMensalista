package com.example.mensalistas.repositorio;

import com.example.mensalistas.modelo.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorioJogador extends JpaRepository<Jogador, Long> {
}
