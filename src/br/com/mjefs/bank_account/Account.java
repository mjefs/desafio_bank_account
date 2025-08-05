package br.com.mjefs.bank_account;

public class Account {

    private String nome;
    private Double saldo;
    private Double chequeEspecial;
    private Boolean validacaoCheque;

    public Account(String nome, Double saldo) {
        this.nome = nome;
        this.saldo = saldo;
        depositar(saldo);
    }

    public void depositar(Double valor){
      if (valor <= 500){
          this.chequeEspecial = 50.00;
          this.saldo = valor;
      } else {
          this.saldo = valor;
          this.chequeEspecial = valor * 0.50;
      }
    }

    public void pagamentoBoleto(Double valorBoleto){
        this.saldo = this.saldo -  valorBoleto;
    }

    public void saque(Double saque){
        this.saldo = this.saldo -  saque;
    }

    public void validacaoCheque(Boolean validacaoCheque){
        this.validacaoCheque = validacaoCheque ;
    }


    public String getNome() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    public Double getSaldo() {
        return saldo;
    }

    public Double getChequeEspecial() {
        return chequeEspecial;
    }

    public void setChequeEspecial(Double chequeEspecial) {
        this.chequeEspecial = chequeEspecial;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getValidacaoCheque() {
        return validacaoCheque;
    }

    public void setValidacaoCheque(Boolean validacaoCheque) {
        this.validacaoCheque = validacaoCheque;
    }
}
