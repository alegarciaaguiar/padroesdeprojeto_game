package br.com.alegarcia.lavoura.state;

import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

/**
 * PADRÃO STATE - lavoura sob tempestade.
 * Não dá para entrar no campo: o produtor perde o turno e o tempo abre depois.
 */
public class LavouraSobTempestade implements EstadoLavoura {
    @Override
    public String getNome() {
        return "Sob tempestade";
    }

    @Override
    public boolean inicioDoTurno(Produtor produtor) {
        PainelFazenda.efeito("Chuva forte! Impossível entrar no talhão. Turno perdido.");
        produtor.mudarEstado(new LavouraSaudavel());
        return false;
    }

    @Override
    public boolean bloqueiaNovasCondicoes() {
        return true;
    }
}
