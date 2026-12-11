package br.com.alegarcia.lavoura.observer;

import br.com.alegarcia.lavoura.modelo.Produtor;

/**
 * PADRÃO OBSERVER - interface do observador.
 * Quem quiser acompanhar a safra se cadastra no produtor.
 */
public interface ObservadorSafra {
    void aoOcorrer(EventoSafra evento, Produtor produtor, String origem, int valor);
}
