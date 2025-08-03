/*
Jogo da velha feito em Java
Criado por @MiloMilow
Licença: MIT
*/

import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        String[][] tabuleiro = {
            {"1", "2", "3"},
            {"4", "5", "6"},
            {"7", "8", "9"}
        };
        Scanner sc = new Scanner(System.in);
        String jogador = "X";
        int jogadas = 0;
        boolean venceu = false;

        while (jogadas < 9 && !venceu) {
            imprimirTabuleiro(tabuleiro);
            System.out.print("Jogador " + jogador + ", escolha uma posição (1-9): ");
            String pos = sc.next();
            boolean jogadaValida = false;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (tabuleiro[i][j].equals(pos)) {
                        tabuleiro[i][j] = jogador;
                        jogadaValida = true;
                        jogadas++;
                    }
                }
            }

            if (!jogadaValida) {
                System.out.println("Posição inválida, tente novamente.");
                continue;
            }

            venceu = verificarVitoria(tabuleiro, jogador);
            if (!venceu) {
                jogador = jogador.equals("X") ? "O" : "X";
            }
        }

        imprimirTabuleiro(tabuleiro);
        if (venceu) {
            System.out.println("Parabéns! Jogador " + jogador + " venceu!");
        } else {
            System.out.println("Empate!");
        }
        sc.close();
    }

    static void imprimirTabuleiro(String[][] tab) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + tab[i][0] + " | " + tab[i][1] + " | " + tab[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }
        System.out.println();
    }

    static boolean verificarVitoria(String[][] tab, String jogador) {
        // Linhas e colunas
        for (int i = 0; i < 3; i++) {
            if (tab[i][0].equals(jogador) && tab[i][1].equals(jogador) && tab[i][2].equals(jogador)) return true;
            if (tab[0][i].equals(jogador) && tab[1][i].equals(jogador) && tab[2][i].equals(jogador)) return true;
        }
        // Diagonais
        if (tab[0][0].equals(jogador) && tab[1][1].equals(jogador) && tab[2][2].equals(jogador)) return true;
        if (tab[0][2].equals(jogador) && tab[1][1].equals(jogador) && tab[2][0].equals(jogador)) return true;
        return false;
    }
}