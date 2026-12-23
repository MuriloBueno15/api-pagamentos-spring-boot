package com.murilobueno.pagamentos.model;

import com.murilobueno.pagamentos.model.enums.FormaPagamento;
import com.murilobueno.pagamentos.model.enums.StatusPagamento;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "pagamentos")

public class Pagamento {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(precision = 19, scale = 2, nullable = false)
  private BigDecimal valor;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private FormaPagamento formaPagamento;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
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
