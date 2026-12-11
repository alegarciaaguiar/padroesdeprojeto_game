package br.com.alegarcia.lavoura.modelo;

import br.com.alegarcia.lavoura.state.LavouraSobTempestade;
import br.com.alegarcia.lavoura.ui.PainelFazenda;
import br.com.alegarcia.lavoura.util.Sorteio;

/** Talhão 2. Chega junto com frentes de chuva (25% de tempestade). */
public class NuvemDeGafanhotos extends Praga {
    public NuvemDeGafanhotos() {
        super("Nuvem de gafanhotos", 55, 12);
    }

    @Override
    public void atacar(Produtor produtor) {
        PainelFazenda.dano("Milhares de gafanhotos descem sobre a plantação!");
        produtor.sofrerDano(agressividade, getNome());
        if (Sorteio.chance(25)) {
            PainelFazenda.efeito("Uma tempestade acompanha a nuvem de gafanhotos!");
            produtor.aplicarCondicao(new LavouraSobTempestade());
        }
    }
}
