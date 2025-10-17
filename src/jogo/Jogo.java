package jogo;
import padrao.*;
public class Jogo {
    public static void main(String[] args) {
    Jogador naveJogador= new NaveJogador("Trasnformers");

    Inimigo i1 = new NaveInimiga("NaveInimiga1");
    Inimigo i2 = new NaveInimiga("NaveInimiga2");
    Inimigo i3 = new NaveInimiga("NaveInimiga3");

    i1.adicionarAlvo(naveJogador);
    i2.adicionarAlvo(naveJogador);
    i3.adicionarAlvo(naveJogador);


    naveJogador.adicionarAcao(Acao.RECUAR);
    naveJogador.adicionarAcao(Acao.VIRAR_DIREITA);
    naveJogador.adicionarAcao(Acao.VIRAR_ESQUERDA);
    }
}