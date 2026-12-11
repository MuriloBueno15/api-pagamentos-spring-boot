package com.murilobueno.pagamentos.model;

import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;

import java.math.BigDecimal;

public class Pagamento {
  private Long id;
  private BigDecimal valor;
  private FormaPagamento formaPagamento;
  private StatusPagamento status;

  public Pagamento(Long id, BigDecimal valor, FormaPagamento formaPagamento,
                   StatusPagamento status) {
    this.id = id;
    this.valor = valor;
    this.formaPagamento = formaPagamento;
    this.status = status;
  }

  public Pagamento() {
  }

  public Long getId() {
    return this.id;
  }

  public BigDecimal getValor() {
    return this.valor;
  }

  public FormaPagamento getFormaPagamento() {
    return this.formaPagamento;
  }

  public StatusPagamento getStatus() {
    return this.status;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setValor(BigDecimal valor) {
    this.valor = valor;
  }

  public void setFormaPagamento(FormaPagamento formaPagamento) {
    this.formaPagamento = formaPagamento;
  }

  public void setStatus(StatusPagamento status) {
    this.status = status;
  }
}
