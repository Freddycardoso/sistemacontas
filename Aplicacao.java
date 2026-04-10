package aplicacao.sistemacontas;

import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Aplicacao {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas contas serao cadastradas? ");
        int n = sc.nextInt();
        List<Entidade> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.println("Dados da conta #" + (i + 1) + ":");
            System.out.print("Qual é o numero da conta? ");
            int numeroConta = sc.nextInt();
            while (hasNumeroConta(list, numeroConta)) {
                System.out.println("Numero de conta ja cadastrado! Tente novamente.");
                numeroConta = sc.nextInt();
            }
            sc.nextLine();
            System.out.print("Qual é o nome do titular da conta? ");
            String nomeTitular = sc.nextLine();
            System.out.print("Qual é o saldo inicial da conta? ");
            double saldo = sc.nextDouble();
            Entidade conta = new Entidade(numeroConta, nomeTitular, saldo);
            list.add(conta);
            System.out.println();

        }
        System.out.println("================================================");
        System.out.println("--------------Modulo de Segurança--------------");
        System.out.println();
        System.out.print("Digite uma conta que deseja bloquear: ");
        int numeroContaB = sc.nextInt();
        Entidade contaBuscada = list.stream().filter(c -> c.getNumeroConta() == numeroContaB).findFirst().orElse(null);
        if (contaBuscada == null) {
            System.out.print("Numero de conta nao encontrado!");
        } else if (!contaBuscada.isAtiva()) {
            System.out.print("Essa conta já foi bloqueada!");
        } else {
            contaBuscada.setAtiva(false);
            System.out.print("Conta bloqueada com sucesso!");
        }
        System.out.println();
        System.out.println("================================================");
        System.out.println("--------------Modulo de Saque--------------");
        System.out.println();
        System.out.print("Digite o número da conta na qual você deseja sacar: ");
        int numeroContaS = sc.nextInt();
        Entidade buscaSaque = list.stream().filter(c -> c.getNumeroConta() == numeroContaS).findFirst().orElse(null);
        if (buscaSaque == null) {
            System.out.print("Numero de conta nao encontrado!");
        } else if (!buscaSaque.isAtiva()) {
            System.out.print("Essa conta já foi bloqueada!");
        } else {
            System.out.print("Digite o valor que deseja sacar: ");
            double valorSaque = sc.nextDouble();
            if (valorSaque > buscaSaque.getSaldo()) {
                System.out.print("Saldo insuficiente!");
            } else {
                buscaSaque.valorFinal(valorSaque);
                System.out.printf("Saque realizado com sucesso! Novo saldo: %.2f", buscaSaque.getSaldo());
            }
        }
        System.out.println();
        System.out.println("================================================");
        System.out.println("-----------------Relatório Final----------------");
        System.out.println();
        double totalAtivo = list.stream().filter(c -> c.isAtiva()).mapToDouble(c -> c.getSaldo()).sum();
        System.out.printf("Saldo total das contas ativas: %.2f", totalAtivo);

        System.out.println();
        System.out.println("Lista das contas: ");
        for (Entidade conta : list) {
            System.out.println(conta);
        }

        sc.close();
    }

    public static boolean hasNumeroConta(List<Entidade> list, int numeroConta) {
        return list.stream().anyMatch(c -> c.getNumeroConta() == numeroConta);
    }

}
