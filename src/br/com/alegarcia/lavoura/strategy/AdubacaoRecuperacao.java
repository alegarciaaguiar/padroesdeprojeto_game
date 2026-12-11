package br.com.alegarcia.lavoura.strategy;

import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

/**
 * PADRÃO STRATEGY - adubação de recuperação: devolve saúde à lavoura.
 */
public class AdubacaoRecuperacao implements EstrategiaManejo {
    private static final int RECUPERACAO = 15;

    @Override
    public String getDescricao() {
        return "Adubação de Recuperação";
    }

    @Override
    public void executar(Produtor produtor, Praga praga) {
        produtor.recuperarLavoura(RECUPERACAO);
        PainelFazenda.acao(produtor.getNome() + " aduba a lavoura e recupera " + RECUPERACAO
                + " de saúde. [Saúde: " + produtor.getSaude() + "/" + produtor.getSaudeMaxima() + "]");
    }
}
