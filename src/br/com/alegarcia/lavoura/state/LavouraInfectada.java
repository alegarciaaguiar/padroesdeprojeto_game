package br.com.alegarcia.lavoura.state;

import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

/**
 * PADRÃO STATE - lavoura infectada por fungo.
 * Perde 5 de saúde por turno durante 3 turnos e depois volta a Saudável.
 */
public class LavouraInfectada implements EstadoLavoura {
    private static final int PERDA = 5;
    private int turnosRestantes = 3;

    @Override
    public String getNome() {
        return "Infectada por fungo (" + turnosRestantes + " turnos)";
    }

    @Override
    public boolean inicioDoTurno(Produtor produtor) {
        PainelFazenda.efeito("O fungo se espalha pelas folhas!");
        produtor.sofrerDano(PERDA, "Fungo");
        turnosRestantes--;
        if (turnosRestantes == 0 && produtor.lavouraViva()) {
            PainelFazenda.efeito("A infecção foi controlada naturalmente.");
            produtor.mudarEstado(new LavouraSaudavel());
        }
        return produtor.lavouraViva();
    }
}
