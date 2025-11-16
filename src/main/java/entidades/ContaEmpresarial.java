package entidades;

import excecoes.SaldoInsuficienteException;

public class ContaEmpresarial extends ContaBancaria {

    // Poderia ter regras complexas de limite de faturamento, etc.
    // Para este exemplo, vamos usar uma regra de saque similar à poupança.
    
    public ContaEmpresarial(String numeroConta, Usuario titular, double saldoInicial) {
        super(numeroConta, titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }

        // Regra de negócio da Conta Empresarial (ex: não permite saldo negativo)
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque empresarial.");
        }
        
        this.saldo -= valor;
        this.adicionarTransacao("SAQUE", -valor);
    }
}

