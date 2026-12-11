package br.com.alegarcia.lavoura.factory;

import br.com.alegarcia.lavoura.modelo.Praga;

/**
 * PADRÃO FACTORY METHOD - criador abstrato.
 * criarPraga() é o método fábrica: cada subclasse decide qual praga nasce.
 * O jogo só conhece Praga e FabricaDePragas, nunca "new LagartaDoCartucho()".
 */
public abstract class FabricaDePragas {

    protected abstract Praga criarPraga();

    public Praga detectarPraga() {
        return criarPraga();
    }

    public static FabricaDePragas doTalhao(int talhao) {
        return switch (talhao) {
            case 1 -> new FabricaLagarta();
            case 2 -> new FabricaGafanhotos();
            default -> new FabricaFerrugem();
        };
    }
}
