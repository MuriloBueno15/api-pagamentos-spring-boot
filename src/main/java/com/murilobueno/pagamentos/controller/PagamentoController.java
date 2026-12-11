package com.murilobueno.pagamentos.controller;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class PagamentoController {
  @GetMapping("/pagamentos")
  public Pagamento listarPagamentos() {
    Pagamento pagamento = new Pagamento(1L, new BigDecimal("150.00"),
        FormaPagamento.PIX, StatusPagamento.PENDENTE);
    return pagamento;
  }
}
