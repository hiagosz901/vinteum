package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class PrimaryController {

    // area cartas jogador
    @FXML private HBox mesaDoJogador;

    // area cartas mesa
    @FXML private HBox mesaDoComputador;

    // imagem do monte
    @FXML private ImageView monte;

    // pontos da mesa
    @FXML private Label pontosMesa;

    // pontos jogador
    @FXML private Label pontosJogador;

    // texto resultado
    @FXML private Label resultado;

    // jogo atual
    private Jogo jogo;

    // inicia tela
    @FXML
    public void initialize() {
        novoJogo();
    }

    // turno jogador
    public void turno(){
        if (jogo == null) {
            novoJogo();
        }

        // carta para jogador
        jogo.distribuiCartaParaJogador(jogo.getJogador());

        // carta para mesa
        if (jogo.getJogador().getPontos() <= 21) {
            jogo.distribuiCartaParaJogador(jogo.getComputador());
        }

        atualizar();

        if (jogo.acabou()) {
            resultado.setText(jogo.resultado());
            monte.setDisable(true);
        }
    }

    // atualiza tela
    public void atualizar(){
        pontosJogador.setText("Jogador: " + jogo.getJogador().getPontos());
        pontosMesa.setText("Mesa: " + jogo.getComputador().getPontos());
        
        mesaDoJogador.getChildren().clear();
        mesaDoComputador.getChildren().clear();

        jogo.getJogador().getCartas().forEach((carta) -> mesaDoJogador.getChildren().add(imagemCarta(carta)));
        jogo.getComputador().getCartas().forEach((carta) -> mesaDoComputador.getChildren().add(imagemCarta(carta)));
    }

    // reinicia jogo
    public void novoJogo(){
        jogo = new Jogo();
        mesaDoJogador.getChildren().clear();
        mesaDoComputador.getChildren().clear();
        pontosJogador.setText("Jogador: 0");
        pontosMesa.setText("Mesa: 0");
        resultado.setText("");
        monte.setDisable(false);
    }

    // pede carta
    public void pedirCarta(){
       turno();
    }

    // para jogador
    public void parar(){
        if (jogo == null) {
            novoJogo();
        }

        jogo.pararJogador();
        jogo.jogarComputador();
        atualizar();
        resultado.setText(jogo.resultado());
        monte.setDisable(true);
    }
    

    // mostra carta
    private ImageView imagemCarta(Carta carta) {
        ImageView imagem = new ImageView(App.class.getResource(carta.imagePath()).toString());
        imagem.setFitHeight(95);
        imagem.setFitWidth(77);
        imagem.setPreserveRatio(true);
        return imagem;
    }

}
