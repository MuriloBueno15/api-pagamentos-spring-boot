package com.murilobueno.pagamentos.strategy;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.model.enums.FormaPagamento;

public interface PagamentoStrategy {
  void processar(Pagamento pagamento);

  FormaPagamento getFormaPagamento();
}
