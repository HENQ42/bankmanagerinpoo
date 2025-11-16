package entidades;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import excecoes.SaldoInsuficienteException;

public abstract class ContaBancaria {

    protected final String numeroConta;
    protected double saldo;
    protected final Usuario titular;
    protected List<Transacao> transacoes;

    public ContaBancaria(String numeroConta, Usuario titular, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.transacoes = new ArrayList<>();
        
        // Inicia o saldo e registra a primeira transação (depósito inicial)
        // Isso garante que o extrato sempre reflita a realidade
        if (saldoInicial > 0) {
            this.depositar(saldoInicial, "DEPÓSITO INICIAL");
        } else {
            this.saldo = 0;
        }
    }

    /**
     * Comportamento padrão de depósito, comum a todas as contas.
     */
    public void depositar(double valor) {
        this.depositar(valor, "DEPÓSITO");
    }

    // Método privado para permitir um "tipo" customizado no construtor
    private void depositar(double valor, String tipo) {
        if (valor > 0) {
            this.saldo += valor;
            this.adicionarTransacao(tipo, valor);
        } else {
            System.out.println("Valor de depósito deve ser positivo.");
        }
    }

    /**
     * Comportamento de saque é ABSTRATO.
     * Cada tipo de conta (Corrente, Poupanca) implementará sua própria regra.
     * Isso é o Princípio Aberto/Fechado (OCP).
     */
    public abstract void sacar(double valor) throws SaldoInsuficienteException;

    /**
     * Helper interno para adicionar transações ao extrato.
     */
    protected void adicionarTransacao(String tipo, double valor) {
        // O valor é negativo para saques, mas o registro deve ser positivo
        double valorAbsoluto = Math.abs(valor);
        
        Transacao transacao = new Transacao(LocalDateTime.now(), tipo, valorAbsoluto, this.saldo);
        this.transacoes.add(transacao);
    }

    // Getters
    public String getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Usuario getTitular() {
        return titular;
    }

    public List<Transacao> getExtrato() {
        return new ArrayList<>(transacoes); // Retorna uma CÓPIA para proteger a lista original
    }
    
    @Override
    public String toString() {
        return String.format("Conta [Nº: %s, Titular: %s, Saldo: R$ %.2f]", 
            numeroConta, 
            titular.getNome(), 
            saldo);
    }
}

