package br.com.challenge.conversordemoedas.principal;

import java.io.IOException;
import java.util.Scanner;

import br.com.challenge.conversordemoedas.modelos.ApiService;
import br.com.challenge.conversordemoedas.modelos.DadosConversao;

public class Principal {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        ApiService apiService = new ApiService();

        int opcao;
        boolean opcaoValida = true;

        do {
            System.out.println("--- Conversor de Moedas ---");
            System.out.println("1) Dólar => Peso argentino\r\n" + //
                    "2) Peso argentino => Dólar\r\n" + //
                    "3) Dólar => Real brasileiro\r\n" + //
                    "4) Real brasileiro => Dólar\r\n" + //
                    "5) Dólar => Peso colombiano\r\n" + //
                    "6) Peso colombiano => Dólar\r\n" + //
                    "7) Sair");
            System.out.println("---------");
            System.out.print("Digite a operação que você deseja realizar: ");
            opcao = scanner.nextInt();
            String moedaBase = "";
            String moedaDestino = "";
            double valorInicial;
            switch (opcao) {
                case 1:
                    moedaBase = "USD";
                    moedaDestino = "ARS";
                    break;
                case 2:
                    moedaBase = "ARS";
                    moedaDestino = "USD";
                    break;
                case 3:
                    moedaBase = "USD";
                    moedaDestino = "BRL";
                    break;
                case 4:
                    moedaBase = "BRL";
                    moedaDestino = "USD";
                    break;
                case 5:
                    moedaBase = "USD";
                    moedaDestino = "COP";
                    break;
                case 6:
                    moedaBase = "COP";
                    moedaDestino = "USD";
                    break;
                case 7:
                    System.out.println("Encerrando o programa...");
                    opcaoValida = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    opcaoValida = false;
                    break;
            }
            if (opcaoValida) {
                System.out.print("Digite o valor que você deseja converter: ");
                valorInicial = scanner.nextDouble();
                DadosConversao dadosConversao = apiService.realizarConversao(moedaBase, moedaDestino, valorInicial);
                if (dadosConversao == null || !dadosConversao.result().equals("success")) {
                    System.out.println("Erro ao obter a conversão!" + dadosConversao);
                } else {
                    double valorConvertido = dadosConversao.conversionResult();
                    System.out.println(valorInicial + " [" + moedaBase + "] corresponde ao valor de " + valorConvertido + " [" + moedaDestino + "]");
                    
                }
            }
        } while (opcao != 7);

        
        scanner.close();
    }
}