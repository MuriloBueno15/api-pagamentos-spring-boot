package com.murilobueno.pagamentos.service;

import com.murilobueno.pagamentos.model.Pagamento;
import org.springframework.stereotype.Service;

@Service
public class NotificacaoService {
  public void notificarPagamento(Pagamento pagamento){
    System.out.println("Notificação: Pagamento "
        + pagamento.getId() + " com status " + pagamento.getStatus());
  }
}
