package com.murilobueno.pagamentos.facade;

import com.murilobueno.pagamentos.model.Pagamento;
import com.murilobueno.pagamentos.service.NotificacaoService;
import com.murilobueno.pagamentos.service.PagamentoService;
import org.springframework.stereotype.Component;

@Component
public class PagamentoFacade {
  private final PagamentoService pagamentoService;
  private final NotificacaoService notificacaoService;

  public PagamentoFacade(PagamentoService pagamentoService,
                         NotificacaoService notificacaoService) {
    this.pagamentoService = pagamentoService;
    this.notificacaoService = notificacaoService;
  }
  public Pagamento realizarPagamento(Pagamento pagamento){
    Pagamento pagamentoCadastrado = pagamentoService.cadastrarPagamento(pagamento);
    notificacaoService.notificarPagamento(pagamentoCadastrado);
    return pagamentoCadastrado;
  }
}
