package com.example;

public class Carta {

    // numero da carta
    private int numero;

    // naipe da carta
    private Naipe naipe;

    public Carta(int numero, Naipe naipe) {
        this.numero = numero;
        this.naipe = naipe;
    }

    public int getNumero() {
        return numero;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    // valor no jogo
    public int getValor() {
        if (numero > 10) {
            return 10;
        }

        return numero;
    }

    // nome da imagem
    public String imagePath() {

        String valor;

        switch (numero) {
            case 1:
                valor = "Ace";
                break;
            case 11:
                valor = "Jack";
                break;
            case 12:
                valor = "Queen";
                break;
            case 13:
                valor = "King";
                break;
            default:
                valor = String.valueOf(numero);
        }

        return "classic-cards/" + valor + naipe + ".png";
    }
}
