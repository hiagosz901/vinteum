package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Monte {

    // cartas do monte
    private List<Carta> cartas = new ArrayList<>();

    public Monte() {

        // cria baralho
        for (Naipe naipe : Naipe.values()) {

            for (int numero = 1; numero <= 13; numero++) {

                cartas.add(new Carta(numero, naipe));

            }
        }
    }

    // embaralha cartas
    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    // pega carta
    public Carta virar() {

        if (cartas.isEmpty()) {
            return null;
        }

        return cartas.remove(0);
    }
}
