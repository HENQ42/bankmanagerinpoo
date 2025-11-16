package entidades;

import excecoes.SaldoInsuficienteException;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String numeroConta, Usuario titular, double saldoInicial) {
        super(numeroConta, titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }

        // Regra de negócio da Conta Poupança
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente.");
        }
        
        this.saldo -= valor;
        this.adicionarTransacao("SAQUE", -valor);
    }

    // Exemplo de OCP: esta conta pode ter comportamentos que a CC não tem
    public void renderJuros(double taxaPercentual) {
        double juros = this.saldo * (taxaPercentual / 100);
        if (juros > 0) {
            this.saldo += juros;
            this.adicionarTransacao("RENDIMENTO", juros);
        }
    }
}

