package br.com.alegarcia.lavoura.modelo;

import br.com.alegarcia.lavoura.state.LavouraInfectada;
import br.com.alegarcia.lavoura.state.LavouraSobTempestade;
import br.com.alegarcia.lavoura.ui.PainelFazenda;
import br.com.alegarcia.lavoura.util.Sorteio;

/** Talhão 3 (praga chefe): a doença mais temida da soja. */
public class FerrugemAsiatica extends Praga {
    public FerrugemAsiatica() {
        super("Ferrugem-asiática", 90, 16);
    }

    @Override
    public void atacar(Produtor produtor) {
        switch (Sorteio.entre0e(3)) {
            case 0 -> {
                PainelFazenda.dano("Uma chuva de esporos cobre todo o talhão!");
                produtor.sofrerDano(agressividade + 4, getNome());
                produtor.aplicarCondicao(new LavouraInfectada());
            }
            case 1 -> {
                PainelFazenda.dano("O clima úmido favorece a ferrugem e traz temporal!");
                produtor.sofrerDano(agressividade, getNome());
                produtor.mudarEstado(new LavouraSobTempestade());
            }
            default -> {
                PainelFazenda.dano("Pústulas se espalham e as folhas começam a cair.");
                produtor.sofrerDano(agressividade - 6, getNome());
            }
        }
    }
}
