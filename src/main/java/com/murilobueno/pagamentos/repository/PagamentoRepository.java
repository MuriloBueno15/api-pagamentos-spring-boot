package com.murilobueno.pagamentos.repository;

import com.murilobueno.pagamentos.model.Pagamento;

import org.springframework.data.jpa.repository.JpaRepository;


public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

}
