package controle;

import estrutura.ListaCircular;
import modelo.Jogador;

public class Partida {
    private final ListaCircular lista;
    private boolean emAndamento;
    private int turnosAvancados;

    public Partida() {
        lista = new ListaCircular();
        emAndamento = false;
        turnosAvancados = 0;
    }

    public boolean adicionarJogador(String nome) {
        if (emAndamento && lista.estaVazia()) {
            emAndamento = false;
        }
        return lista.inserir(nome);
    }

    public boolean removerJogador(String nome) {
        boolean removeu = lista.remover(nome);

        if (lista.estaVazia()) {
            emAndamento = false;
        }

        return removeu;
    }

    public boolean iniciarPartida() {
        if (lista.estaVazia()) {
            return false;
        }

        if (!lista.definirAtualNoInicio()) {
            return false;
        }

        emAndamento = true;
        turnosAvancados = 0;
        return true;
    }

    public Jogador proximoTurno() {
        if (!emAndamento || lista.estaVazia()) {
            return null;
        }

        Jogador proximo = lista.avancar();

        if (proximo != null) {
            turnosAvancados++;
        }

        return proximo;
    }

    public boolean encerrarPartida() {
        if (!emAndamento) {
            return false;
        }

        emAndamento = false;
        lista.limparAtual();
        return true;
    }

    public Jogador getJogadorAtual() {
        if (!emAndamento) {
            return null;
        }
        return lista.getAtual();
    }

    public Jogador[] getJogadores() {
        return lista.listar();
    }

    public int getQuantidadeJogadores() {
        return lista.getQuantidade();
    }

    public int getTurnosAvancados() {
        return turnosAvancados;
    }

    public boolean isEmAndamento() {
        return emAndamento;
    }

    public String getPercursoCiclo() {
        return lista.percorrerCiclo();
    }

    public boolean verificarIntegridade() {
        return lista.estaCircularIntegra();
    }
}
