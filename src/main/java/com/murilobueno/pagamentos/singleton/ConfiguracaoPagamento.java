package com.murilobueno.pagamentos.singleton;

public class ConfiguracaoPagamento {
 private static final ConfiguracaoPagamento INSTANCE = new ConfiguracaoPagamento();

 private ConfiguracaoPagamento(){

 }
  public static ConfiguracaoPagamento getInstance(){
   return INSTANCE;
  }
}