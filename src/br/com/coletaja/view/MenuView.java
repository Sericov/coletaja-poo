package br.com.coletaja.view;

import java.util.ArrayList;
import java.util.Scanner;

import br.com.coletaja.model.PontoColeta;
import br.com.coletaja.service.SistemaColetaJa;

public class MenuView {
    private Scanner sc;
    private SistemaColetaJa sistema;

    public MenuView() {
        this.sc = new Scanner(System.in);
        this.sistema = new SistemaColetaJa();
    }

    public Scanner getSc() {
        return sc;
    }

    public void setSc(Scanner sc) {
        this.sc = sc;
    }

    public SistemaColetaJa getSistema() {
        return sistema;
    }

    public void setSistema(SistemaColetaJa sistema) {
        this.sistema = sistema;
    }

    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n=== COLETA JA ===");
            System.out.println("1 - Buscar pontos de coleta");
            System.out.println("2 - Cadastrar ponto");
            System.out.println("3 - Cadastrar material");
            System.out.println("4 - Avaliar ponto");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    buscarPontos();
                    break;
                case 2:
                    cadastrarPonto();
                    break;
                case 3:
                    cadastrarMaterial();
                    break;
                case 4:
                    avaliarPonto();
                    break;
                case 5:
                    System.out.println("Encerrando programa...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 5);

        sc.close();
    }

    private void buscarPontos() {
        if (sistema.getPontos().isEmpty()) {
            System.out.println("Nenhum ponto cadastrado ainda.");
            return;
        }

        System.out.print("Digite o endereco para buscar pontos de coleta: ");
        String endereco = sc.nextLine();
        ArrayList<PontoColeta> encontrados = sistema.buscarPontosPorEndereco(endereco);

        if (encontrados.isEmpty()) {
            System.out.println("Nenhum ponto encontrado para esse endereco.");
            return;
        }

        for (PontoColeta ponto : encontrados) {
            System.out.println("Ponto encontrado: " + ponto);
        }
    }

    private void cadastrarPonto() {
        System.out.print("Digite o nome do ponto: ");
        String nome = sc.nextLine();
        System.out.print("Digite o endereco: ");
        String endereco = sc.nextLine();

        sistema.cadastrarPonto(nome, endereco);
        System.out.println("Ponto cadastrado com sucesso!");
    }

    private void cadastrarMaterial() {
        System.out.print("Digite o nome do material: ");
        String nome = sc.nextLine();

        sistema.cadastrarMaterial(nome);
        System.out.println("Material cadastrado com sucesso!");
    }

    private void avaliarPonto() {
        if (sistema.getPontos().isEmpty()) {
            System.out.println("Nenhum ponto cadastrado para avaliar.");
            return;
        }

        System.out.println("Pontos cadastrados:");
        for (int i = 0; i < sistema.getPontos().size(); i++) {
            System.out.println((i + 1) + " - " + sistema.getPontos().get(i));
        }

        System.out.print("Escolha o numero do ponto para avaliar: ");
        int numeroPonto = lerInteiro();

        System.out.print("Digite a avaliacao (1-5): ");
        int avaliacao = lerInteiro();

        boolean avaliou = sistema.avaliarPonto(numeroPonto - 1, avaliacao);

        if (avaliou) {
            System.out.println("Ponto avaliado com sucesso!");
        } else {
            System.out.println("Numero do ponto ou avaliacao invalida.");
        }
    }

    private int lerInteiro() {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada invalida. Digite apenas numeros: ");
            sc.nextLine();
        }

        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}
