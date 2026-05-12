package com.example.mensalistas.controlador;

import com.example.mensalistas.modelo.Jogador;
import com.example.mensalistas.modelo.Pagamento;
import com.example.mensalistas.servico.ServicoJogador;
import com.example.mensalistas.servico.ServicoPagamento;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ControladorApi {

    private final ServicoJogador servicoJogador;
    private final ServicoPagamento servicoPagamento;

    public ControladorApi(ServicoJogador servicoJogador, ServicoPagamento servicoPagamento) {
        this.servicoJogador = servicoJogador;
        this.servicoPagamento = servicoPagamento;
    }

    @GetMapping(value = "/jogadores", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Jogador> listarJogadores() {
        return servicoJogador.buscarTodos();
    }

    @GetMapping(value = "/jogadores/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Jogador> obterJogador(@PathVariable Long id) {
        return servicoJogador.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/jogadores")
    public ResponseEntity<Jogador> criarJogador(@RequestBody Jogador jogador) {
        Jogador salvo = servicoJogador.salvar(jogador);
        return ResponseEntity.created(URI.create("/api/jogadores/" + salvo.getCodJogador())).body(salvo);
    }

    @PutMapping("/jogadores/{id}")
    public ResponseEntity<Jogador> atualizarJogador(@PathVariable Long id, @RequestBody Jogador jogador) {
        return servicoJogador.buscarPorId(id).map(jogadorExistente -> {
            jogadorExistente.setNome(jogador.getNome());
            jogadorExistente.setEmail(jogador.getEmail());
            jogadorExistente.setDatanasc(jogador.getDatanasc());
            return ResponseEntity.ok(servicoJogador.salvar(jogadorExistente));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/jogadores/{id}")
    public ResponseEntity<Void> excluirJogador(@PathVariable Long id) {
        if (servicoJogador.buscarPorId(id).isPresent()) {
            servicoJogador.excluirPorId(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/jogadores/{id}/pagamentos")
    public ResponseEntity<List<Pagamento>> listarPagamentosDoJogador(@PathVariable Long id) {
        if (servicoJogador.buscarPorId(id).isPresent()) {
            return ResponseEntity.ok(servicoPagamento.buscarPorJogadorCodJogador(id));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/pagamentos")
    public List<Pagamento> listarPagamentos() {
        return servicoPagamento.buscarTodos();
    }

    @GetMapping("/pagamentos/{id}")
    public ResponseEntity<Pagamento> obterPagamento(@PathVariable Long id) {
        return servicoPagamento.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/pagamentos")
    public ResponseEntity<Pagamento> criarPagamento(@RequestBody Pagamento pagamento) {
        Pagamento salvo = servicoPagamento.salvar(pagamento);
        return ResponseEntity.created(URI.create("/api/pagamentos/" + salvo.getCodPagamento())).body(salvo);
    }

    @PutMapping("/pagamentos/{id}")
    public ResponseEntity<Pagamento> atualizarPagamento(@PathVariable Long id, @RequestBody Pagamento pagamento) {
        return servicoPagamento.buscarPorId(id).map(pagamentoExistente -> {
            pagamentoExistente.setAno(pagamento.getAno());
            pagamentoExistente.setMes(pagamento.getMes());
            pagamentoExistente.setValor(pagamento.getValor());
            pagamentoExistente.setJogador(pagamento.getJogador());
            return ResponseEntity.ok(servicoPagamento.salvar(pagamentoExistente));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/pagamentos/{id}")
    public ResponseEntity<Void> excluirPagamento(@PathVariable Long id) {
        if (servicoPagamento.buscarPorId(id).isPresent()) {
            servicoPagamento.excluirPorId(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
