import entidades.ContaPoupanca;
import entidades.ContaCorrente;
import entidades.ContaEmpresarial;
import servicos.Banco;
import entidades.ContaBancaria;
import servicos.TipoConta;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Banco meuBanco = new Banco();

        System.out.println("=== 1. Criando Clientes e Contas ===");

        // 2 clientes com 1 conta bancária cada
        meuBanco.criarUsuario("Ana Silva", "111.111.111-11");
        meuBanco.criarConta("111.111.111-11", TipoConta.CORRENTE, 500); // Conta 1001

        meuBanco.criarUsuario("Bruno Costa", "222.222.222-22");
        meuBanco.criarConta("222.222.222-22", TipoConta.POUPANCA, 1000); // Conta 1002

        // 2 clientes com 2 contas bancárias cada
        meuBanco.criarUsuario("Carla Dias", "333.333.333-33");
        meuBanco.criarConta("333.333.333-33", TipoConta.CORRENTE, 200); // Conta 1003
        meuBanco.criarConta("333.333.333-33", TipoConta.POUPANCA, 3000); // Conta 1004

        meuBanco.criarUsuario("Daniel Moreira", "444.444.444-44");
        meuBanco.criarConta("444.444.444-44", TipoConta.CORRENTE, 1500); // Conta 1005
        meuBanco.criarConta("444.444.444-44", TipoConta.POUPANCA, 500);  // Conta 1006

        // 1 cliente com 3 contas (poupança, corrente e empresarial)
        meuBanco.criarUsuario("Elisa Fernandes", "555.555.555-55");
        meuBanco.criarConta("555.555.555-55", TipoConta.POUPANCA, 10000); // Conta 1007
        meuBanco.criarConta("555.555.555-55", TipoConta.CORRENTE, 800);   // Conta 1008
        meuBanco.criarConta("555.555.555-55", TipoConta.EMPRESARIAL, 50000); // Conta 1009

        System.out.println("\n=== 2. Realizando Movimentações ===");
        
        // Depósito (add)
        meuBanco.realizarDeposito("1001", 150); // Ana (Corrente)
        
        // Saque (remove)
        meuBanco.realizarSaque("1002", 200); // Bruno (Poupança)
        
        // Saque usando Cheque Especial (set)
        System.out.println("\n--- Teste Cheque Especial (Conta 1003) ---");
        meuBanco.consultarExtrato("1003"); // Saldo inicial 200
        meuBanco.realizarSaque("1003", 300); // Carla (Corrente) - Deve usar 100 do limite
        meuBanco.consultarExtrato("1003"); // Saldo deve ser -100

        // Teste de falha de saque (Saldo Insuficiente)
        System.out.println("\n--- Teste Saque Insuficiente (Conta 1002) ---");
        meuBanco.realizarSaque("1002", 5000); // Bruno (Poupança) - Saldo é 800 (1000 - 200)

        // Teste de rendimento (método específico de Poupança)
        ContaBancaria contaPoupanca = meuBanco.buscarContaPorNumero("1004");
        if (contaPoupanca instanceof ContaPoupanca) {
            ((ContaPoupanca) contaPoupanca).renderJuros(0.5); // Rende 0.5%
        }

        System.out.println("\n=== 3. Consultando Extratos ===");
        meuBanco.consultarExtrato("1001"); // Extrato de Ana
        meuBanco.consultarExtrato("1004"); // Extrato de Carla (Poupança, com rendimento)

        System.out.println("\n=== 4. Listagens ===");

        // Listar as contas bancárias de um cliente a partir do CPF
        System.out.println("\n--- Contas de Carla (CPF 333...): ---");
        List<ContaBancaria> contasCarla = meuBanco.listarContasPorCpf("333.333.333-33");
        for (ContaBancaria conta : contasCarla) {
            System.out.println(conta);
        }

        // Listar todas as contas existentes no banco
        System.out.println("\n--- Todas as Contas do Banco ---");
        List<ContaBancaria> todasAsContas = meuBanco.listarTodasAsContas();
        System.out.println("Total de contas no banco: " + todasAsContas.size());
        for (ContaBancaria conta : todasAsContas) {
            System.out.println(conta);
        }
    }
}

