package br.com.alegarcia.lavoura.factory;

import br.com.alegarcia.lavoura.modelo.NuvemDeGafanhotos;
import br.com.alegarcia.lavoura.modelo.Praga;

/** PADRÃO FACTORY METHOD - criador concreto do talhão 2. */
public class FabricaGafanhotos extends FabricaDePragas {
    @Override
    protected Praga criarPraga() {
        return new NuvemDeGafanhotos();
    }
}
