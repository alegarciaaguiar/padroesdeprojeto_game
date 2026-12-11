package br.com.alegarcia.lavoura.util;

import java.util.Random;

/**
 * Centraliza os sorteios do jogo (clima, ataques das pragas...).
 * Aceita uma semente para repetir sempre a mesma safra: --seed 7
 */
public final class Sorteio {
    private static Random random = new Random();

    private Sorteio() {
    }

    public static void definirSemente(long semente) {
        random = new Random(semente);
    }

    public static boolean chance(int porcentagem) {
        return random.nextInt(100) < porcentagem;
    }

    public static int entre0e(int limiteExclusivo) {
        return random.nextInt(limiteExclusivo);
    }
}
