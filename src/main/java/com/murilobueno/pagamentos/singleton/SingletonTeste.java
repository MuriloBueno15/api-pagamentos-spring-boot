package com.murilobueno.pagamentos.singleton;

public class SingletonTeste {
  public static void main(String[] args) {
    ConfiguracaoPagamento configuracao1 = ConfiguracaoPagamento.getInstance();
    ConfiguracaoPagamento configuracao2 = ConfiguracaoPagamento.getInstance();
    System.out.println(configuracao1 == configuracao2);
  }

}
