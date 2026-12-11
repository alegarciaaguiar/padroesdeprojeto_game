package br.com.alegarcia.lavoura.decorator;

/**
 * PADRÃO DECORATOR - decorador concreto: adjuvante melhora a aplicação (+4).
 */
public class Adjuvante extends ReforcoFerramenta {
    public Adjuvante(Ferramenta base) {
        super(base);
    }

    @Override
    public String getNome() {
        return base.getNome() + " + Adjuvante";
    }

    @Override
    public int getEficacia() {
        return base.getEficacia() + 4;
    }
}
