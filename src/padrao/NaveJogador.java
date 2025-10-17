package padrao;

import java.util.ArrayList;
import java.util.List;

public class NaveJogador implements Jogador {

    private List<Inimigo> lista;
    private String nome;
    private Acao acao;

    public NaveJogador(String nome) {
        this.nome = nome;
        lista = new ArrayList<>();
    }



    @Override
    public void notificar() {
        for( Inimigo inimigo : lista){
            inimigo.atualizar(acao);

        }
    }

    @Override
    public void adaicionarInimigo(Inimigo inimigo) {

    }

    @Override
    public void adicionarAcao(Acao acao) {
        this.acao = acao;
        notificar();
    }
}
