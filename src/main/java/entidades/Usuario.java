package entidades;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nome;
    private final String cpf; // CPF é final, pois é um identificador que não muda
    private List<ContaBancaria> contas;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contas = new ArrayList<>(); // Sempre inicializar a lista!
    }

    public void adicionarConta(ContaBancaria conta) {
        this.contas.add(conta);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public List<ContaBancaria> getContas() {
        return contas;
    }

    @Override
    public String toString() {
        return "Usuario [Nome: " + nome + ", CPF: " + cpf + ", Contas: " + contas.size() + "]";
    }
}

