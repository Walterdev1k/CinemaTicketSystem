package com.cinema.tickets;

import java.util.Scanner;

public class CinemaTicketManager {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        exibirMenu();
    }

    private static void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE INGRESSOS DE CINEMA ===");
            System.out.println("1. Criar Ingresso Normal");
            System.out.println("2. Criar Meia Entrada");
            System.out.println("3. Criar Ingresso Família");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    criarIngressoNormal();
                    break;
                case 2:
                    criarMeiaEntrada();
                    break;
                case 3:
                    criarIngressoFamilia();
                    break;
                case 4:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 4);
    }

    private static void criarIngressoNormal() {
        System.out.println("\n--- Criando Ingresso Normal ---");

        System.out.print("Nome do filme: ");
        String nomeFilme = scanner.nextLine();

        System.out.print("Valor do ingresso: R$ ");
        double valor = scanner.nextDouble();

        System.out.print("É dublado? (true/false): ");
        boolean isDublado = scanner.nextBoolean();
        scanner.nextLine(); // Limpar buffer

        IngressoNormal ingresso = new IngressoNormal(valor, nomeFilme, isDublado);
        exibirDetalhesIngresso(ingresso);
    }

    private static void criarMeiaEntrada() {
        System.out.println("\n--- Criando Meia Entrada ---");

        System.out.print("Nome do filme: ");
        String nomeFilme = scanner.nextLine();

        System.out.print("Valor do ingresso: R$ ");
        double valor = scanner.nextDouble();

        System.out.print("É dublado? (true/false): ");
        boolean isDublado = scanner.nextBoolean();
        scanner.nextLine(); // Limpar buffer

        MeiaEntrada ingresso = new MeiaEntrada(valor, nomeFilme, isDublado);
        exibirDetalhesIngresso(ingresso);
    }

    private static void criarIngressoFamilia() {
        System.out.println("\n--- Criando Ingresso Família ---");

        System.out.print("Nome do filme: ");
        String nomeFilme = scanner.nextLine();

        System.out.print("Valor por pessoa: R$ ");
        double valor = scanner.nextDouble();

        System.out.print("É dublado? (true/false): ");
        boolean isDublado = scanner.nextBoolean();

        System.out.print("Número de pessoas: ");
        int numeroPessoas = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer

        IngressoFamilia ingresso = new IngressoFamilia(valor, nomeFilme, isDublado, numeroPessoas);
        exibirDetalhesIngresso(ingresso);
    }

    private static void exibirDetalhesIngresso(Ingresso ingresso) {
        System.out.println("\n=== DETALHES DO INGRESSO ===");
        System.out.println(ingresso);
        System.out.println("============================");

        System.out.println("\nPressione Enter para continuar...");
        scanner.nextLine(); // Aguardar Enter
    }
}
