package br.com.alegarcia.lavoura.decorator;

/**
 * PADRÃO DECORATOR - decorador abstrato.
 * Envolve outra ferramenta e repassa as chamadas. Como o reforço também é
 * uma Ferramenta, dá para aplicar um reforço em cima do outro.
 */
public abstract class ReforcoFerramenta implements Ferramenta {
    protected final Ferramenta base;

    protected ReforcoFerramenta(Ferramenta base) {
        this.base = base;
    }

    @Override
    public String getNome() {
        return base.getNome();
    }

    @Override
    public int getEficacia() {
        return base.getEficacia();
    }
}
