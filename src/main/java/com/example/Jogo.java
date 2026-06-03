package com.example;

public class Jogo {

    // baralho
    protected Monte monte = new Monte();

    // jogador
    protected Jogador jogador = new Jogador();

    // computador
    protected Computador computador = new Computador();

    public Jogo() {
        monte.embaralhar();
    }

    // entrega carta
    public Carta distribuiCartaParaJogador(Jogador jogador) {

        if (jogador.parou()) {
            return null;
        }

        Carta carta = monte.virar();

        if (carta != null) {
            jogador.receberCarta(carta);
        }

        return carta;
    }

    // para jogador
    public void pararJogador() {
        jogador.parar();
    }

    // jogada da mesa
    public void jogarComputador() {
        while (computador.getPontos() < 17) {
            distribuiCartaParaJogador(computador);
        }
    }

    // verifica fim
    public boolean acabou() {
        return jogador.getPontos() > 21 || computador.getPontos() > 21 || jogador.parou();
    }

    // texto resultado
    public String resultado() {

        if (jogador.getPontos() > 21) {
            return "Jogador perdeu!";
        }

        if (computador.getPontos() > 21) {
            return "Jogador venceu!";
        }

        if (jogador.getPontos() > computador.getPontos()) {
            return "Jogador venceu!";
        }

        if (computador.getPontos() > jogador.getPontos()) {
            return "Computador venceu!";
        }

        return "Empate!";
    }

    // pega jogador
    public Jogador getJogador() {
        return jogador;
    }

    // pega computador
    public Computador getComputador() {
        return computador;
    }
}
