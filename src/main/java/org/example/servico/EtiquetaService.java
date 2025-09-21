package org.example.servico;

import org.example.frete.CalculadoraFrete;
import org.example.dominio.Entrega;

public class EtiquetaService {

    private final CalculadoraFrete calculadoraFrete;

    // injeçao de dependencia
    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        this.calculadoraFrete = calculadoraFrete;
    }

    public String gerarEtiqueta(Entrega entrega) {
        double valorFrete = calculadoraFrete.calcular(entrega);

        return """
                Destinatário: %s
                Endereço: %s
                Valor do Frete: R$ %.2f
                """.formatted(entrega.getDestinatario(), entrega.getEndereco(), valorFrete);
    }

    public String gerarResumoPedido(Entrega entrega) {
        double valorFrete = calculadoraFrete.calcular(entrega);

        return """
                Pedido para %s
                Tipo de Frete: %s
                Valor: R$ %.2f
                """.formatted(entrega.getDestinatario(), entrega.getTipoFrete(), valorFrete);
    }
}
