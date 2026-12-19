package com.murilobueno.pagamentos.strategy;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import org.springframework.stereotype.Component;

@Component
public class BoletoStrategy implements PagamentoStrategy {

  @Override
  public void processar(Pagamento pagamento) {
    System.out.println("Processando pagamento via BOLETO");
    pagamento.setStatus(StatusPagamento.PENDENTE);
  }
  @Override
  public FormaPagamento getFormaPagamento(){
    return FormaPagamento.BOLETO;
  }
}
