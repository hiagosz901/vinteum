package com.example;

import java.util.ArrayList;
import java.util.List;

public class Jogador {

    // pontos do jogador
    private int pontos = 0;

    // cartas na mao
    private List<Carta> cartas = new ArrayList<>();

    // jogador parou
    private boolean parou = false;

    // recebe carta
    public void receberCarta(Carta carta){
        cartas.add(carta);
        pontos += carta.getValor();
    }

    // lista cartas
    public List<Carta> getCartas(){
        return cartas;
    }

    // total pontos
    public int getPontos(){
        return pontos;
    }

    // verifica se parou
    public boolean parou(){
        return parou;
    }

    // para jogada
    public void parar(){
        parou = true;
    }
}
