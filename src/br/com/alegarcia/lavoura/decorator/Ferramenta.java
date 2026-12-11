package br.com.alegarcia.lavoura.decorator;

/**
 * PADRÃO DECORATOR - componente.
 * Qualquer ferramenta de manejo, com ou sem reforços aplicados.
 */
public interface Ferramenta {
    String getNome();

    int getEficacia();
}
