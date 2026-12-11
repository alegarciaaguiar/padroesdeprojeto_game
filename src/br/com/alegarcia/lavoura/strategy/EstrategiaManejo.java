package br.com.alegarcia.lavoura.strategy;

import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;

/**
 * PADRÃO STRATEGY - interface.
 * Cada forma de manejo é uma classe. O produtor troca de estratégia a cada
 * turno sem nenhum switch/if dentro dele.
 */
public interface EstrategiaManejo {
    String getDescricao();

    void executar(Produtor produtor, Praga praga);
}
