package com.murilobueno.pagamentos.service;


import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;

import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service

public class PagamentoService  {
  private final List<Pagamento> pagamentoService = new ArrayList<>();
  private Long contador = 1L;


  public List<Pagamento> listarPagamentos() {
    return pagamentoService;
  }

  public Pagamento cadastrarPagamento(Pagamento pagamento) {
    pagamento.setId(contador++);
    pagamento.setStatus(StatusPagamento.PENDENTE);
    pagamentoService.add(pagamento);
    return pagamento;
  }
}
