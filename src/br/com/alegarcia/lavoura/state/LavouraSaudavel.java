package br.com.alegarcia.lavoura.state;

import br.com.alegarcia.lavoura.modelo.Produtor;

/**
 * PADRÃO STATE - lavoura saudável: turno normal.
 */
public class LavouraSaudavel implements EstadoLavoura {
    @Override
    public String getNome() {
        return "Saudável";
    }

    @Override
    public boolean inicioDoTurno(Produtor produtor) {
        return true;
    }
}
