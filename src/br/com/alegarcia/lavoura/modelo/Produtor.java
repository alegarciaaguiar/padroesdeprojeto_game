package br.com.alegarcia.lavoura.modelo;

import br.com.alegarcia.lavoura.decorator.Ferramenta;
import br.com.alegarcia.lavoura.observer.EventoSafra;
import br.com.alegarcia.lavoura.observer.ObservadorSafra;
import br.com.alegarcia.lavoura.state.EstadoLavoura;
import br.com.alegarcia.lavoura.state.LavouraSaudavel;
import br.com.alegarcia.lavoura.strategy.EstrategiaManejo;
import br.com.alegarcia.lavoura.strategy.ManejoMecanico;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

import java.util.ArrayList;
import java.util.List;

/**
 * Personagem principal. A "vida" é a saúde da lavoura e a "mana" são os insumos.
 *
 * Aqui os padrões se encontram:
 *  - State: guarda o estado atual da lavoura e delega o início do turno a ele
 *  - Strategy: guarda o manejo escolhido e delega a ação a ele
 *  - Observer: é o sujeito, avisa os observadores a cada evento
 *  - Decorator: usa uma Ferramenta que pode estar reforçada
 *
 * Criado pelo ProdutorBuilder.
 */
public class Produtor {
    private final String nome;
    private final String perfil;
    private final int forca;
    private final int conhecimento;
    private final int saudeMaxima;
    private final int insumosMaximos;

    private int saude;
    private int insumos;
    private int nivel = 1;
    private int experiencia = 0;

    private Ferramenta ferramenta;
    private EstadoLavoura estado = new LavouraSaudavel();
    private EstrategiaManejo manejo = new ManejoMecanico();
    private final List<ObservadorSafra> observadores = new ArrayList<>();

    public Produtor(String nome, String perfil, int forca, int conhecimento,
                    int saudeMaxima, int insumosMaximos, Ferramenta ferramenta) {
        this.nome = nome;
        this.perfil = perfil;
        this.forca = forca;
        this.conhecimento = conhecimento;
        this.saudeMaxima = saudeMaxima;
        this.insumosMaximos = insumosMaximos;
        this.saude = saudeMaxima;
        this.insumos = insumosMaximos;
        this.ferramenta = ferramenta;
    }

    // ---------- Observer ----------

    public void adicionarObservador(ObservadorSafra observador) {
        observadores.add(observador);
    }

    public void notificar(EventoSafra evento, String origem, int valor) {
        for (ObservadorSafra o : observadores) {
            o.aoOcorrer(evento, this, origem, valor);
        }
    }

    // ---------- State ----------

    public boolean iniciarTurno() {
        return estado.inicioDoTurno(this);
    }

    public void mudarEstado(EstadoLavoura novo) {
        estado = novo;
        notificar(EventoSafra.ESTADO_ALTERADO, novo.getNome(), 0);
    }

    /** Condição causada por uma praga; respeita o estado atual. */
    public void aplicarCondicao(EstadoLavoura condicao) {
        if (!estado.bloqueiaNovasCondicoes()) {
            mudarEstado(condicao);
        }
    }

    // ---------- Strategy ----------

    public void definirManejo(EstrategiaManejo novoManejo) {
        manejo = novoManejo;
    }

    public void executarManejo(Praga praga) {
        manejo.executar(this, praga);
    }

    // ---------- Decorator ----------

    public void trocarFerramenta(Ferramenta reforcada) {
        ferramenta = reforcada;
        PainelFazenda.info("Ferramenta atualizada: " + ferramenta.getNome()
                + " (eficácia " + ferramenta.getEficacia() + ")");
        notificar(EventoSafra.FERRAMENTA_REFORCADA, ferramenta.getNome(), ferramenta.getEficacia());
    }

    // ---------- regras do produtor ----------

    public void sofrerDano(int quantidade, String origem) {
        saude = Math.max(0, saude - quantidade);
        PainelFazenda.dano("A lavoura perdeu " + quantidade + " de saúde. [Saúde: " + saude + "/" + saudeMaxima + "]");
        notificar(EventoSafra.LAVOURA_DANIFICADA, origem, quantidade);
    }

    public void recuperarLavoura(int quantidade) {
        saude = Math.min(saudeMaxima, saude + quantidade);
    }

    public boolean gastarInsumos(int quantidade) {
        if (insumos < quantidade) {
            return false;
        }
        insumos -= quantidade;
        return true;
    }

    public void ganharExperiencia(int xp) {
        experiencia += xp;
        PainelFazenda.info("+" + xp + " de experiência de campo.");
        if (experiencia >= 40) {
            nivel++;
            experiencia = 0;
            saude = saudeMaxima;
            insumos = insumosMaximos;
            PainelFazenda.info("Subiu para o nível " + nivel + "! Lavoura e insumos restaurados.");
            notificar(EventoSafra.SUBIU_DE_NIVEL, nome, nivel);
        }
    }

    /** Entre um talhão e outro: limpa condições e repõe parte da saúde e dos insumos. */
    public void prepararProximoTalhao() {
        estado = new LavouraSaudavel();
        saude = Math.min(saudeMaxima, saude + 30);
        insumos = Math.min(insumosMaximos, insumos + 10);
        PainelFazenda.info("Entressafra: lavoura recuperada. [Saúde: " + saude + "/" + saudeMaxima
                + " | Insumos: " + insumos + "/" + insumosMaximos + "]");
    }

    public boolean lavouraViva() {
        return saude > 0;
    }

    public String resumo() {
        return "Produtor(a): " + nome + " - " + perfil + " (nível " + nivel + ")\n"
                + "Saúde da lavoura: " + saude + "/" + saudeMaxima + " | Insumos: " + insumos + "/" + insumosMaximos + "\n"
                + "Condição: " + estado.getNome() + "\n"
                + "Ferramenta: " + ferramenta.getNome() + " (eficácia " + ferramenta.getEficacia() + ")\n"
                + "Último manejo: " + manejo.getDescricao();
    }

    // ---------- getters ----------

    public String getNome() {
        return nome;
    }

    public String getPerfil() {
        return perfil;
    }

    public int getForca() {
        return forca;
    }

    public int getConhecimento() {
        return conhecimento;
    }

    public int getSaude() {
        return saude;
    }

    public int getSaudeMaxima() {
        return saudeMaxima;
    }

    public int getInsumos() {
        return insumos;
    }

    public Ferramenta getFerramenta() {
        return ferramenta;
    }
}
