package br.com.alegarcia.lavoura.strategy;

import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.observer.EventoSafra;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

/**
 * PADRÃO STRATEGY - aplicação de defensivo: gasta 10 de insumos.
 * O conhecimento técnico do produtor aumenta o efeito.
 */
public class AplicacaoDefensivo implements EstrategiaManejo {
    private static final int CUSTO = 10;

    @Override
    public String getDescricao() {
        return "Aplicação de Defensivo";
    }

    @Override
    public void executar(Produtor produtor, Praga praga) {
        if (!produtor.gastarInsumos(CUSTO)) {
            PainelFazenda.acao("Insumos insuficientes (" + produtor.getInsumos() + "/" + CUSTO
                    + ")! O tanque saiu vazio e o turno foi perdido.");
            return;
        }
        int controle = 18 + produtor.getConhecimento() / 2;
        PainelFazenda.acao(produtor.getNome() + " pulveriza defensivo e reduz a infestação em "
                + controle + ".");
        praga.reduzirInfestacao(controle);
        produtor.notificar(EventoSafra.PRAGA_ATINGIDA, praga.getNome(), controle);
    }
}
