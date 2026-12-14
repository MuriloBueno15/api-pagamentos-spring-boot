package com.murilobueno.pagamentos.controller;

import java.util.List;
import java.util.ArrayList;
import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;



@RestController
public class PagamentoController {

  private List<Pagamento> pagamentos = new ArrayList<>();
  private Long contador = 1L;

  @GetMapping("/pagamentos")
  public List<Pagamento> listarPagamentos() {
    return pagamentos;
  }
  @PostMapping("/pagamentos")
  public ResponseEntity<Pagamento> cadastrarPagamento(@RequestBody Pagamento pagamento) {
    pagamento.setId(contador++);
    pagamento.setStatus(StatusPagamento.PENDENTE);
    pagamentos.add(pagamento);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(pagamento);
  }

}
