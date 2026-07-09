package Unidade6;

import java.util.Scanner;

public class Prova2Exe {
    public Scanner sc = new Scanner(System.in);
    public String[] mochila;
    public int[] pesos;
    public int capacidadeMaxima;
    public int posicaoFim = 0;

    public Prova2Exe() {
        System.out.print("Digite o tamanho da mochila: ");
        int tamanho = sc.nextInt();

        System.out.print("Digite a capacidade máxima da mochila(kg): ");
        capacidadeMaxima = sc.nextInt();
        sc.nextLine();

        mochila = new String[tamanho];
        pesos = new int[tamanho];

        int opcao;

        do {
            System.out.println(" MENU ");
            System.out.println("1 - Inserir item");
            System.out.println("2 - Imprimir mochila");
            System.out.println("3 - Item mais pesado");
            System.out.println("4 - Ordenar mochila");
            System.out.println("5 - Excluir item");
            System.out.println("6 - Sair");

            System.out.print("Opção:");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome do item que quer inserir:");
                    String item = sc.nextLine();

                    System.out.print("Peso do item:");
                    int peso = sc.nextInt();
                    sc.nextLine();

                    inserirItem(item, peso);
                    break;

                case 2:
                    System.out.println("Itens da mochila: ");
                    imprimirMochila();
                    break;

                case 3:
                    System.out.println("Item mais pesado: " + valorItemMaisPesado());
                    break;

                case 4:
                    ordenarMochila();
                    System.out.println("Mochila ordenada");
                    break;

                case 5:
                    System.out.print("Digite o item para excluir: ");
                    String itemExcluir = sc.nextLine();

                    excluirItem(itemExcluir);
                    break;

                case 6:
                    System.out.println("Programa Encerrado");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
        while (opcao != 6);

        sc.close();
    }

    public void inserirItem(String item, int peso) {
        if (posicaoFim >= mochila.length) {
            System.out.println("Mochila cheia");
            return;
        }

        int soma = 0;

        for (int i = 0; i < posicaoFim; i++) {
            soma += pesos[i];
        }

        if (soma + peso > capacidadeMaxima) {
            System.out.println("Peso máximo excedido");
            return;
        }

        mochila[posicaoFim] = item;
        pesos[posicaoFim] = peso;
        posicaoFim++;

        System.out.println("Item inserido");
    }

    public void imprimirMochila() {
        if (posicaoFim == 0) {
            System.out.println("Mochila vazia");
            return;
        }

        for (int i = posicaoFim - 1; i >= 0; i--) {
            System.out.println(mochila[i] + " - Peso: " + pesos[i]);
        }
    }

    public String valorItemMaisPesado() {
        if (posicaoFim == 0) {
            return "Mochila vazia";
        }

        int maior = 0;

        for (int i = 1; i < posicaoFim; i++) {
            if (pesos[i] > pesos[maior]) {
                maior = i;
            }
        }

        return mochila[maior] + " - Peso: " + pesos[maior] + "kg";
    }

    public void ordenarMochila() {
        int tempPeso;
        String tempItem;

        for (int i = 0; i < posicaoFim - 1; i++) {
            if (pesos[i] > pesos[i + 1]) {
                tempPeso = pesos[i];
                pesos[i] = pesos[i + 1];
                pesos[i + 1] = tempPeso;

                tempItem = mochila[i];
                mochila[i] = mochila[i + 1];
                mochila[i + 1] = tempItem;

                i = -1;
            }
        }
    }

    public void excluirItem(String item) {
        for (int i = 0; i < posicaoFim; i++) {

            if (mochila[i].equalsIgnoreCase(item)) {
                for (int j = i; j < posicaoFim - 1; j++) {
                    mochila[j] = mochila[j + 1];
                    pesos[j] = pesos[j + 1];
                }

                mochila[posicaoFim - 1] = null;
                pesos[posicaoFim - 1] = 0;
                posicaoFim--;

                System.out.println("Item excluído");
                return;
            }
        }

        System.out.println("Item não encontrado");
    }

    public static void main(String[] args) {
        new Prova2Exe();
    }
}