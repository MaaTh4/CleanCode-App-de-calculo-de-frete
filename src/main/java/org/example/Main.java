package org.example;

import org.example.dominio.Entrega;
import org.example.dominio.EntregaInvalidaException;
import org.example.dominio.TipoFrete;
import org.example.frete.CalculadoraFrete;
import org.example.servico.EtiquetaService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Entrega entrega = null;

        while (entrega == null) {
            try {

                System.out.print("Digite o nome do destinatário: ");
                String destinatario = scanner.nextLine();

                System.out.print("Digite o endereço de entrega: ");
                String endereco = scanner.nextLine();

                System.out.print("Digite o peso do pacote (kg): ");
                double peso = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Digite o tipo de frete (EXPRESSO, PADRAO, ECONOMICO): ");
                String tipoFreteInput = scanner.nextLine().toUpperCase();

                TipoFrete tipoFrete = TipoFrete.valueOf(tipoFreteInput);


                entrega = new Entrega(endereco, peso, tipoFrete, destinatario);

            } catch (EntregaInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Por favor, digite os dados novamente.\n");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: Tipo de frete inválido.");
                System.out.println("Opções válidas: EXPRESSO, PADRAO, ECONOMICO.\n");
            }
        }


        CalculadoraFrete calculadora = entrega.getTipoFrete().getCalculadora();
        EtiquetaService etiquetaService = new EtiquetaService(calculadora);

        System.out.println("\n===== ETIQUETA DE ENTREGA =====");
        System.out.println(etiquetaService.gerarEtiqueta(entrega));

        System.out.println("\n===== RESUMO DO PEDIDO =====");
        System.out.println(etiquetaService.gerarResumoPedido(entrega));

        scanner.close();
    }
}
