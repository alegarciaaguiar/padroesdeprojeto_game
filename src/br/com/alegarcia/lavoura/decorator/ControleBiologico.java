package br.com.alegarcia.lavoura.decorator;

/**
 * PADRÃO DECORATOR - decorador concreto: inimigos naturais (+6).
 */
public class ControleBiologico extends ReforcoFerramenta {
    public ControleBiologico(Ferramenta base) {
        super(base);
    }

    @Override
    public String getNome() {
        return base.getNome() + " + Controle Biológico";
    }

    @Override
    public int getEficacia() {
        return base.getEficacia() + 6;
    }
}
