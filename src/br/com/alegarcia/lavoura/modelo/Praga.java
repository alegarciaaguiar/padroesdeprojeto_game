package br.com.alegarcia.lavoura.modelo;

/**
 * Produto abstrato criado pelas fábricas de pragas (Factory Method).
 * A "vida" da praga é o nível de infestação; cada praga ataca do seu jeito.
 */
public abstract class Praga {
    private final String nome;
    private int infestacao;
    protected final int agressividade;

    protected Praga(String nome, int infestacao, int agressividade) {
        this.nome = nome;
        this.infestacao = infestacao;
        this.agressividade = agressividade;
    }

    public abstract void atacar(Produtor produtor);

    public void reduzirInfestacao(int quantidade) {
        infestacao = Math.max(0, infestacao - quantidade);
    }

    public boolean ativa() {
        return infestacao > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getInfestacao() {
        return infestacao;
    }
}
