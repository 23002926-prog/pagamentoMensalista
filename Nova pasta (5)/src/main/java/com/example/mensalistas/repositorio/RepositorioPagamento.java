package com.example.mensalistas.repositorio;

import com.example.mensalistas.modelo.Pagamento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorioPagamento extends JpaRepository<Pagamento, Long> {
    List<Pagamento> buscarPorJogadorCodJogador(Long codJogador);
}
