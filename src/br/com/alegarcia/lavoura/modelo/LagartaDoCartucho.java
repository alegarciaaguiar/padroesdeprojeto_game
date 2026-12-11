package br.com.alegarcia.lavoura.modelo;

import br.com.alegarcia.lavoura.state.LavouraInfectada;
import br.com.alegarcia.lavoura.ui.PainelFazenda;
import br.com.alegarcia.lavoura.util.Sorteio;

/** Talhão 1. As feridas que deixa nas folhas podem abrir caminho para fungos (30%). */
public class LagartaDoCartucho extends Praga {
    public LagartaDoCartucho() {
        super("Lagarta-do-cartucho", 35, 8);
    }

    @Override
    public void atacar(Produtor produtor) {
        PainelFazenda.dano("A lagarta devora o cartucho do milho!");
        produtor.sofrerDano(agressividade, getNome());
        if (Sorteio.chance(30)) {
            PainelFazenda.efeito("As folhas feridas foram atacadas por fungo!");
            produtor.aplicarCondicao(new LavouraInfectada());
        }
    }
}
