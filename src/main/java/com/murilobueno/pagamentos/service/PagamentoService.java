package com.murilobueno.pagamentos.service;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import com.murilobueno.pagamentos.repository.PagamentoRepository;
import com.murilobueno.pagamentos.strategy.PagamentoStrategy;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class PagamentoService  {

  public List<Pagamento> listarPagamentos() {
    return pagamentoRepository.findAll();
  }

  public Pagamento cadastrarPagamento(Pagamento pagamento) {
    PagamentoStrategy estrategia =
        buscarEstrategia(pagamento.getFormaPagamento());
    pagamento.setId(null);
    pagamento.setStatus(StatusPagamento.PENDENTE);
    estrategia.processar(pagamento);
    return pagamentoRepository.save(pagamento);
  }

  private final List<PagamentoStrategy> estrategias;
  private final PagamentoRepository pagamentoRepository;

  public PagamentoService(List<PagamentoStrategy> estrategias,
                          PagamentoRepository pagamentoRepository) {

    this.estrategias = estrategias;
    this.pagamentoRepository = pagamentoRepository;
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
