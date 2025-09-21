package org.example.dominio;

public final class Entrega {
    private final String endereco;
    private final double peso;
    private final TipoFrete tipoFrete;
    private final String destinatario;

    public Entrega(String endereco, double peso, TipoFrete tipoFrete, String destinatario) {
        if (endereco == null || endereco.isBlank()) {
            throw new EntregaInvalidaException("Endereço não pode ser vazio.");
        }

        if (destinatario == null || destinatario.isBlank()) {
            throw new EntregaInvalidaException("Destinatário não pode ser vazio.");
        }

        if (peso < 0.1) {
            throw new EntregaInvalidaException("Peso deve ser maior que 0.1kg.");
        }

        if (tipoFrete == null) {
            throw new EntregaInvalidaException("Tipo de frete não pode ser nulo.");
        }

        this.endereco = endereco;
        this.peso = peso;
        this.tipoFrete = tipoFrete;
        this.destinatario = destinatario;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return peso;
    }

    public TipoFrete getTipoFrete() {
        return tipoFrete;
    }

    public String getDestinatario() {
        return destinatario;
    }
}
