package entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private final LocalDateTime dataHora;
    private final String tipo;
    private final double valor;
    private final double saldoAposTransacao;

    // Usado para formatar a data no extrato
    private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Transacao(LocalDateTime dataHora, String tipo, double valor, double saldoAposTransacao) {
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.valor = valor;
        this.saldoAposTransacao = saldoAposTransacao;
    }

    // Getters
    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public double getSaldoAposTransacao() {
        return saldoAposTransacao;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-10s: R$ %.2f (Saldo: R$ %.2f)", 
            dataHora.format(FORMATADOR), 
            tipo, 
            valor, 
            saldoAposTransacao);
    }
}

