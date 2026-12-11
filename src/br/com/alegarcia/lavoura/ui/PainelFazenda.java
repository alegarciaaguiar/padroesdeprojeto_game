package br.com.alegarcia.lavoura.ui;

import br.com.alegarcia.lavoura.modelo.Praga;
import br.com.alegarcia.lavoura.modelo.Produtor;

import java.util.List;
import java.util.Scanner;

/**
 * PADRÃO FACADE
 * Única porta de entrada/saída com o console. Nenhuma outra classe usa
 * System.out ou Scanner: todas chamam métodos simples desta fachada.
 */
public final class PainelFazenda {
    private static final String LINHA = "-----------------------------------------------------------------";
    private static final Scanner TECLADO = new Scanner(System.in);

    private PainelFazenda() {
    }

    // ===================== mensagens =====================

    public static void acao(String texto) {
        System.out.println(" 🚜 " + texto);
    }

    public static void dano(String texto) {
        System.out.println(" 🐛 " + texto);
    }

    public static void efeito(String texto) {
        System.out.println(" 🌧️  " + texto);
    }

    public static void info(String texto) {
        System.out.println(" 🌱 " + texto);
    }

    public static void conquista(String titulo, String descricao) {
        System.out.println(" 🏅 CONQUISTA: " + titulo + " (" + descricao + ")");
    }

    private static void quadro(String... linhas) {
        System.out.println("\n" + LINHA);
        for (String l : linhas) {
            System.out.println("  " + l);
        }
        System.out.println(LINHA);
    }

    public static void abertura() {
        quadro("🌾 GUARDIÃO DA LAVOURA 🌾",
                "A safra está ameaçada! Três talhões da fazenda foram atacados por pragas.",
                "Escolha seu perfil, maneje bem seus insumos e salve a colheita.");
    }

    public static void mostrarProdutorCriado(Produtor p) {
        info(p.getNome() + " assumiu a fazenda como " + p.getPerfil() + "!");
        System.out.println(p.resumo());
    }

    public static void mostrarSituacao(Produtor p, Praga praga) {
        quadro("SITUAÇÃO DO TALHÃO",
                p.resumo().replace("\n", "\n  "),
                "Praga: " + praga.getNome() + " | Infestação: " + praga.getInfestacao());
    }

    public static void anunciarTalhao(int talhao, Praga praga) {
        quadro("TALHÃO " + talhao + " de 3",
                "Alerta do monitoramento: " + praga.getNome() + " detectada!",
                "Nível de infestação: " + praga.getInfestacao());
    }

    public static void turnoDaPraga(Praga praga) {
        System.out.println("\n> Ataque da praga: " + praga.getNome());
    }

    public static void talhaoSalvo(Praga praga) {
        quadro("✅ TALHÃO SALVO!", praga.getNome() + " foi controlada.");
    }

    public static void safraPerdida() {
        quadro("❌ SAFRA PERDIDA",
                "A lavoura não resistiu ao ataque das pragas.",
                "Revise o manejo e tente uma nova safra!");
    }

    public static void safraSalva() {
        quadro("🏆 COLHEITA GARANTIDA!",
                "Todos os talhões foram protegidos. Parabéns, guardião da lavoura!");
    }

    public static void mostrarConquistas(List<String> conquistas) {
        System.out.println("\nConquistas da safra (" + conquistas.size() + "):");
        if (conquistas.isEmpty()) {
            System.out.println("   nenhuma");
        }
        conquistas.forEach(c -> System.out.println("   ✔ " + c));
    }

    public static void encerramento() {
        info("Fim da safra. Obrigada por jogar Guardião da Lavoura!");
    }

    // ===================== leitura =====================

    public static String perguntarNome() {
        System.out.print("Nome do produtor(a): ");
        String nome = TECLADO.nextLine().trim();
        return nome.isEmpty() ? "Produtor(a)" : nome;
    }

    public static int perguntarPerfil() {
        System.out.println("\nPerfil do produtor:");
        System.out.println("1. Agricultor Tradicional (lavoura resistente, usa a enxada)");
        System.out.println("2. Agrônomo (muitos insumos, aplicações certeiras)");
        System.out.println("3. Técnico Agrícola (equilibrado)");
        System.out.println("4. Piloto de Drone (pulverização de precisão)");
        return lerNumero("Escolha: ");
    }

    public static int perguntarManejo(Produtor p) {
        System.out.println("\nO que fazer neste turno?");
        System.out.println("1. Manejo mecânico com " + p.getFerramenta().getNome());
        System.out.println("2. Aplicar defensivo (gasta 10 de insumos)");
        System.out.println("3. Adubação de recuperação (+15 de saúde da lavoura)");
        return lerNumero("Manejo: ");
    }

    public static int perguntarMelhoria() {
        System.out.println("\n🧪 A cooperativa ofereceu um reforço para sua ferramenta:");
        System.out.println("1. Controle Biológico (+6 de eficácia)");
        System.out.println("2. Adjuvante (+4 de eficácia)");
        System.out.println("3. Dispensar");
        return lerNumero("Escolha: ");
    }

    private static int lerNumero(String pergunta) {
        while (true) {
            System.out.print(pergunta);
            if (!TECLADO.hasNextLine()) {
                return -1;
            }
            try {
                return Integer.parseInt(TECLADO.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite só o número da opção.");
            }
        }
    }

    public static void fechar() {
        TECLADO.close();
    }
}
