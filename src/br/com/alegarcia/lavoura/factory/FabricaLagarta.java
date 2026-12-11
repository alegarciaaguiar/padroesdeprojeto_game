package br.com.alegarcia.lavoura.factory;

import br.com.alegarcia.lavoura.modelo.LagartaDoCartucho;
import br.com.alegarcia.lavoura.modelo.Praga;

/** PADRÃO FACTORY METHOD - criador concreto do talhão 1. */
public class FabricaLagarta extends FabricaDePragas {
    @Override
    protected Praga criarPraga() {
        return new LagartaDoCartucho();
    }
}
