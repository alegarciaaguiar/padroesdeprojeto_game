package br.com.alegarcia.lavoura;

import br.com.alegarcia.lavoura.builder.ProdutorBuilder;
import br.com.alegarcia.lavoura.decorator.Adjuvante;
import br.com.alegarcia.lavoura.decorator.ControleBiologico;
import br.com.alegarcia.lavoura.factory.FabricaDePragas;
import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.observer.EventoSafra;
import br.com.alegarcia.lavoura.observer.SistemaConquistas;
import br.com.alegarcia.lavoura.strategy.AdubacaoRecuperacao;
import br.com.alegarcia.lavoura.strategy.AplicacaoDefensivo;
import br.com.alegarcia.lavoura.strategy.EstrategiaManejo;
import br.com.alegarcia.lavoura.strategy.ManejoMecanico;
import br.com.alegarcia.lavoura.ui.PainelFazenda;
import br.com.alegarcia.lavoura.util.Sorteio;

import java.util.Map;
import java.util.function.Supplier;

/**
 * GUARDIÃO DA LAVOURA
 *
 * Main apenas controla o fluxo da safra (talhões e turnos).
 * Padrões GoF usados:
 *   Builder ........ builder/ProdutorBuilder
 *   Factory Method . factory/FabricaDePragas (+ uma fábrica por talhão)
 *   Decorator ...... decorator/ (reforços empilháveis na ferramenta)
 *   Facade ......... ui/PainelFazenda
 *   Strategy ....... strategy/ (manejo escolhido no turno)
 *   State .......... state/ (saudável, infectada, sob tempestade)
 *   Observer ....... observer/ (conquistas)
 */
public class Main {
    private static final int TOTAL_TALHOES = 3;

    private static final Map<Integer, Supplier<EstrategiaManejo>> MANEJOS = Map.of(
            1, ManejoMecanico::new,
            2, AplicacaoDefensivo::new,
            3, AdubacaoRecuperacao::new);

    public static void main(String[] args) {
        if (args.length == 2 && args[0].equals("--seed")) {
            Sorteio.definirSemente(Long.parseLong(args[1]));
        }

        PainelFazenda.abertura();

        Produtor produtor = new ProdutorBuilder()
                .nome(PainelFazenda.perguntarNome())
                .perfilPorOpcao(PainelFazenda.perguntarPerfil())
                .construir();

        SistemaConquistas conquistas = new SistemaConquistas();
        produtor.adicionarObservador(conquistas);

        PainelFazenda.mostrarProdutorCriado(produtor);

        for (int talhao = 1; talhao <= TOTAL_TALHOES; talhao++) {
            Praga praga = FabricaDePragas.doTalhao(talhao).detectarPraga();
            PainelFazenda.anunciarTalhao(talhao, praga);

            combater(produtor, praga);

            if (!produtor.lavouraViva()) {
                PainelFazenda.safraPerdida();
                break;
            }

            PainelFazenda.talhaoSalvo(praga);
            produtor.notificar(EventoSafra.TALHAO_SALVO, praga.getNome(), talhao);
            produtor.ganharExperiencia(40);

            if (talhao < TOTAL_TALHOES) {
                produtor.prepararProximoTalhao();
                oferecerReforco(produtor);
            } else {
                PainelFazenda.safraSalva();
                produtor.notificar(EventoSafra.SAFRA_CONCLUIDA, praga.getNome(), talhao);
            }
        }

        PainelFazenda.mostrarConquistas(conquistas.getLiberadas());
        PainelFazenda.encerramento();
        PainelFazenda.fechar();
    }

    private static void combater(Produtor produtor, Praga praga) {
        while (produtor.lavouraViva() && praga.ativa()) {
            if (produtor.iniciarTurno()) {
                PainelFazenda.mostrarSituacao(produtor, praga);
                Supplier<EstrategiaManejo> escolhido = MANEJOS.get(PainelFazenda.perguntarManejo(produtor));
                if (escolhido == null) {
                    PainelFazenda.info("Opção inválida, fazendo manejo mecânico.");
                    escolhido = ManejoMecanico::new;
                }
                produtor.definirManejo(escolhido.get());
                produtor.executarManejo(praga);
            }

            if (produtor.lavouraViva() && praga.ativa()) {
                PainelFazenda.turnoDaPraga(praga);
                praga.atacar(produtor);
            }
        }
    }

    private static void oferecerReforco(Produtor produtor) {
        switch (PainelFazenda.perguntarMelhoria()) {
            case 1 -> produtor.trocarFerramenta(new ControleBiologico(produtor.getFerramenta()));
            case 2 -> produtor.trocarFerramenta(new Adjuvante(produtor.getFerramenta()));
            default -> PainelFazenda.info("Reforço dispensado.");
        }
    }
}
