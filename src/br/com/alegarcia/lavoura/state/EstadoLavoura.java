package br.com.alegarcia.lavoura.state;

import br.com.alegarcia.lavoura.modelo.Produtor;

/**
 * PADRÃO STATE - interface.
 * A situação da lavoura muda o que acontece no começo de cada turno.
 */
public interface EstadoLavoura {
    String getNome();

    /** @return true se o produtor consegue agir neste turno. */
    boolean inicioDoTurno(Produtor produtor);

    /** Enquanto estiver sob tempestade, nenhuma nova condição é aplicada. */
    default boolean bloqueiaNovasCondicoes() {
        return false;
    }
}
