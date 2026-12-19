package com.murilobueno.pagamentos.service;


import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;

import com.murilobueno.pagamentos.strategy.PagamentoStrategy;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service

public class PagamentoService {
  private final List<Pagamento> pagamentos = new ArrayList<>();
  private Long contador = 1L;


  public List<Pagamento> listarPagamentos() {
    return pagamentos;
  }

  public Pagamento cadastrarPagamento(Pagamento pagamento) {
    PagamentoStrategy estrategia =
        buscarEstrategia(pagamento.getFormaPagamento());
    pagamento.setId(contador++);
    pagamento.setStatus(StatusPagamento.PENDENTE);
    estrategia.processar(pagamento);
    pagamentos.add(pagamento);
    return pagamento;
  }

  private final List<PagamentoStrategy> estrategias;

  public PagamentoService(List<PagamentoStrategy> estrategias) {
    this.estrategias = estrategias;
  }

  private PagamentoStrategy buscarEstrategia(FormaPagamento formaPagamento) {
    for (PagamentoStrategy estrategia : estrategias) {
      if (estrategia.getFormaPagamento() == formaPagamento) {
        return estrategia;
      }
    }
    throw new IllegalArgumentException("Forma de pagamento não suportada!");
  }
}
