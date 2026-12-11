package br.com.alegarcia.lavoura.factory;

import br.com.alegarcia.lavoura.modelo.FerrugemAsiatica;
import br.com.alegarcia.lavoura.modelo.Praga;

/** PADRÃO FACTORY METHOD - criador concreto do talhão 3. */
public class FabricaFerrugem extends FabricaDePragas {
    @Override
    protected Praga criarPraga() {
        return new FerrugemAsiatica();
    }
}
