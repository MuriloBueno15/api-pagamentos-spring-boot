package com.murilobueno.pagamentos.controller;

import com.murilobueno.pagamentos.facade.PagamentoFacade;
import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.service.PagamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
public class PagamentoController {

  @GetMapping("/pagamentos")
  public List<Pagamento> listarPagamentos() {
   return pagamentoService.listarPagamentos();
  }
  @PostMapping("/pagamentos")
  public ResponseEntity<Pagamento> cadastrarPagamento(@RequestBody Pagamento pagamento) {

    Pagamento pagamentoCadastrado = pagamentoFacade.realizarPagamento(pagamento);
    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(pagamentoCadastrado);



  }

  private final PagamentoService pagamentoService;
  private final PagamentoFacade pagamentoFacade;

  public PagamentoController(PagamentoService pagamentoService, PagamentoFacade pagamentoFacade) {

    this.pagamentoService = pagamentoService;
    this.pagamentoFacade = pagamentoFacade;
  }
}

