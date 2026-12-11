package br.com.alegarcia.lavoura.observer;

import br.com.alegarcia.lavoura.modelo.Produtor;
import br.com.alegarcia.lavoura.ui.PainelFazenda;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * PADRÃO OBSERVER - observador concreto.
 * Escuta os eventos da safra e libera conquistas. O Produtor não conhece
 * nenhuma regra de conquista, ele só avisa o que aconteceu.
 */
public class SistemaConquistas implements ObservadorSafra {
    private final Set<String> liberadas = new LinkedHashSet<>();
    private int reforcos = 0;
    private int danosDeFungo = 0;

    @Override
    public void aoOcorrer(EventoSafra evento, Produtor produtor, String origem, int valor) {
        switch (evento) {
            case TALHAO_SALVO -> {
                liberar("Primeiro Talhão Salvo", "controlou a primeira praga");
                if (origem.contains("Ferrugem")) {
                    liberar("Exterminador da Ferrugem", "venceu a Ferrugem-Asiática");
                }
            }
            case PRAGA_ATINGIDA -> {
                if (valor >= 25) {
                    liberar("Aplicação Certeira", "reduziu 25 ou mais de infestação de uma vez");
                }
            }
            case LAVOURA_DANIFICADA -> {
                if ("Fungo".equals(origem) && ++danosDeFungo >= 3) {
                    liberar("Resistente a Fungos", "aguentou 3 rodadas de fungo");
                }
            }
            case FERRAMENTA_REFORCADA -> {
                if (++reforcos >= 2) {
                    liberar("Mistura Perfeita", "combinou 2 reforços na mesma ferramenta");
                }
            }
            case SUBIU_DE_NIVEL -> liberar("Experiência de Campo", "chegou ao nível " + valor);
            case SAFRA_CONCLUIDA -> {
                if (produtor.getSaude() <= produtor.getSaudeMaxima() / 4) {
                    liberar("Salva no Limite", "colheu com 25% ou menos de saúde");
                }
            }
            default -> {
            }
        }
    }

    private void liberar(String titulo, String descricao) {
        if (liberadas.add(titulo)) {
            PainelFazenda.conquista(titulo, descricao);
        }
    }

    public List<String> getLiberadas() {
        return new ArrayList<>(liberadas);
    }
}
