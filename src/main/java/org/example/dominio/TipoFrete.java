package org.example.dominio;

import org.example.frete.CalculadoraFrete;
import org.example.frete.FreteEconomico;
import org.example.frete.FreteExpresso;
import org.example.frete.FretePadrao;

public enum TipoFrete {
    EXPRESSO {
        @Override
        public CalculadoraFrete getCalculadora() {
            return new FreteExpresso();
        }
    },
    PADRAO {
        @Override
        public CalculadoraFrete getCalculadora() {
            return new FretePadrao();
        }
    },
    ECONOMICO {
        @Override
        public CalculadoraFrete getCalculadora() {
            return new FreteEconomico();
        }
    };

    public abstract CalculadoraFrete getCalculadora();
}

