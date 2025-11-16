package servicos;

import excecoes.SaldoInsuficienteException;
import java.util.ArrayList;
import java.util.List;

import entidades.Usuario;
import entidades.ContaBancaria;
import entidades.ContaCorrente;
import entidades.ContaPoupanca;
import entidades.ContaEmpresarial;
import entidades.Transacao;


public class Banco {

    private List<Usuario> usuarios;
    private long proximoNumeroConta; // Gerador de números de conta

    public Banco() {
        this.usuarios = new ArrayList<>();
        this.proximoNumeroConta = 1001; // Começa em 1001
    }

    // --- CRUD de Usuário ---

    public Usuario criarUsuario(String nome, String cpf) {
        if (buscarUsuarioPorCpf(cpf) != null) {
            System.out.println("Erro: CPF " + cpf + " já cadastrado.");
            return null;
        }
        
        Usuario novoUsuario = new Usuario(nome, cpf);
        this.usuarios.add(novoUsuario);
        System.out.println("Usuário " + nome + " criado com sucesso.");
        return novoUsuario;
    }

    public Usuario buscarUsuarioPorCpf(String cpf) {
        for (Usuario usuario : this.usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null; // Não encontrado
    }

    // --- Operações de Conta ---

    public ContaBancaria criarConta(String cpfUsuario, TipoConta tipo, double saldoInicial) {
        Usuario titular = buscarUsuarioPorCpf(cpfUsuario);
        if (titular == null) {
            System.out.println("Erro: Usuário com CPF " + cpfUsuario + " não encontrado.");
            return null;
        }

        String numeroConta = String.valueOf(proximoNumeroConta++);
        ContaBancaria novaConta;

        switch (tipo) {
            case CORRENTE:
                novaConta = new ContaCorrente(numeroConta, titular, saldoInicial);
                break;
            case POUPANCA:
                novaConta = new ContaPoupanca(numeroConta, titular, saldoInicial);
                break;
            case EMPRESARIAL:
                novaConta = new ContaEmpresarial(numeroConta, titular, saldoInicial);
                break;
            default:
                // Isso não deve acontecer se o Enum estiver correto
                System.out.println("Erro: Tipo de conta inválido.");
                return null;
        }

        titular.adicionarConta(novaConta); // Adiciona a conta à lista do usuário
        System.out.println("Conta " + tipo + " Nº " + numeroConta + " criada para " + titular.getNome());
        return novaConta;
    }

    // Helper para encontrar uma conta em todo o banco
    public ContaBancaria buscarContaPorNumero(String numeroConta) {
        for (Usuario usuario : this.usuarios) {
            for (ContaBancaria conta : usuario.getContas()) {
                if (conta.getNumeroConta().equals(numeroConta)) {
                    return conta;
                }
            }
        }
        return null; // Conta não encontrada
    }

    // --- Operações Bancárias (Extratos, Depósitos, Saques) ---

    public void realizarDeposito(String numeroConta, double valor) {
        ContaBancaria conta = buscarContaPorNumero(numeroConta);
        if (conta != null) {
            conta.depositar(valor);
            System.out.println("Depósito de R$" + valor + " realizado na conta " + numeroConta);
        } else {
            System.out.println("Erro: Conta " + numeroConta + " não encontrada.");
        }
    }

    public void realizarSaque(String numeroConta, double valor) {
        ContaBancaria conta = buscarContaPorNumero(numeroConta);
        if (conta == null) {
            System.out.println("Erro: Conta " + numeroConta + " não encontrada.");
            return;
        }
        
        try {
            conta.sacar(valor);
            System.out.println("Saque de R$" + valor + " realizado na conta " + numeroConta);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro ao sacar da conta " + numeroConta + ": " + e.getMessage());
        }
    }

    public void consultarExtrato(String numeroConta) {
        ContaBancaria conta = buscarContaPorNumero(numeroConta);
        if (conta == null) {
            System.out.println("Erro: Conta " + numeroConta + " não encontrada.");
            return;
        }

        System.out.println("\n--- EXTRATO - Conta: " + numeroConta + " ---");
        System.out.println("Titular: " + conta.getTitular().getNome());
        System.out.println("Tipo: " + conta.getClass().getSimpleName()); // Mostra ContaCorrente, etc.
        
        if (conta.getExtrato().isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        } else {
            for (Transacao t : conta.getExtrato()) {
                System.out.println(t); // Usa o toString() da classe Transacao
            }
        }
        System.out.println("-------------------------------------");
        System.out.printf("SALDO ATUAL: R$ %.2f\n", conta.getSaldo());
        System.out.println("-------------------------------------");
    }

    // --- Listagens (Requisitos) ---

    public List<ContaBancaria> listarContasPorCpf(String cpf) {
        Usuario usuario = buscarUsuarioPorCpf(cpf);
        if (usuario != null) {
            return usuario.getContas(); // Retorna a lista de contas do usuário
        }
        return new ArrayList<>(); // Retorna lista vazia se não achar o usuário
    }

    public List<ContaBancaria> listarTodasAsContas() {
        List<ContaBancaria> todasAsContas = new ArrayList<>();
        for (Usuario usuario : this.usuarios) {
            todasAsContas.addAll(usuario.getContas()); // Adiciona todas as contas de cada usuário
        }
        return todasAsContas;
    }
}

