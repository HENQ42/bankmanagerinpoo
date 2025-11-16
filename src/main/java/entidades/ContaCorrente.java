package entidades;

import excecoes.SaldoInsuficienteException;


public class ContaCorrente extends ContaBancaria {

    private double limiteChequeEspecial;

    public ContaCorrente(String numeroConta, Usuario titular, double saldoInicial) {
        super(numeroConta, titular, saldoInicial);
        this.limiteChequeEspecial = 500.0; // Um limite padrão
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }

        // Regra de negócio da Conta Corrente
        if (valor > (this.saldo + this.limiteChequeEspecial)) {
            throw new SaldoInsuficienteException("Saldo e limite de cheque especial insuficientes.");
        }
        
        this.saldo -= valor;
        this.adicionarTransacao("SAQUE", -valor); // Passa o valor negativo para o helper
        
        if (this.saldo < 0) {
            System.out.println("Atenção: Você está usando o cheque especial.");
        }
    }
}

