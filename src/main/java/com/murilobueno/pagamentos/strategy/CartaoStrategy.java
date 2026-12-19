package com.murilobueno.pagamentos.strategy;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import org.springframework.stereotype.Component;

@Component
public class CartaoStrategy implements PagamentoStrategy {

  @Override
  public void processar(Pagamento pagamento) {
    System.out.println("Processando pagamento via CARTÃO");
    pagamento.setStatus(StatusPagamento.APROVADO);
  }
  @Override
  public FormaPagamento getFormaPagamento(){
    return FormaPagamento.CARTAO;
  }
}

