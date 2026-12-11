package br.com.alegarcia.lavoura.strategy;

import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.observer.EventoSafra;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

/**
 * PADRÃO STRATEGY - manejo mecânico: eficácia da ferramenta + metade da força.
 */
public class ManejoMecanico implements EstrategiaManejo {
    @Override
    public String getDescricao() {
        return "Manejo Mecânico";
    }

    @Override
    public void executar(Produtor produtor, Praga praga) {
        int controle = produtor.getFerramenta().getEficacia() + produtor.getForca() / 2;
        PainelFazenda.acao(produtor.getNome() + " usa " + produtor.getFerramenta().getNome()
                + " e reduz a infestação em " + controle + ".");
        praga.reduzirInfestacao(controle);
        produtor.notificar(EventoSafra.PRAGA_ATINGIDA, praga.getNome(), controle);
    }
}
