package br.com.alegarcia.lavoura.decorator;

/**
 * PADRÃO DECORATOR - componente concreto (ferramenta sem reforço).
 */
public class FerramentaBasica implements Ferramenta {
    private final String nome;
    private final int eficacia;

    public FerramentaBasica(String nome, int eficacia) {
        this.nome = nome;
        this.eficacia = eficacia;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getEficacia() {
        return eficacia;
    }
}
