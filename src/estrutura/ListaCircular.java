package estrutura;

import modelo.Jogador;

public class ListaCircular {
    private Jogador inicio;
    private Jogador fim;
    private Jogador atual;
    private int quantidade;

    public ListaCircular() {
        inicio = null;
        fim = null;
        atual = null;
        quantidade = 0;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Jogador getAtual() {
        return atual;
    }

    public boolean inserir(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        if (existeNome(nome)) {
            return false;
        }

        Jogador novo = new Jogador(nome.trim());

        if (estaVazia()) {
            inicio = novo;
            fim = novo;
            novo.setProximo(inicio);
        } else {
            fim.setProximo(novo);
            novo.setProximo(inicio);
            fim = novo;
        }

        quantidade++;
        return true;
    }

    public boolean existeNome(String nome) {
        if (estaVazia() || nome == null) {
            return false;
        }

        Jogador auxiliar = inicio;

        for (int i = 0; i < quantidade; i++) {
            if (auxiliar.getNome().equalsIgnoreCase(nome.trim())) {
                return true;
            }
            auxiliar = auxiliar.getProximo();
        }

        return false;
    }

    public boolean remover(String nome) {
        if (estaVazia() || nome == null || nome.trim().isEmpty()) {
            return false;
        }

        Jogador anterior = fim;
        Jogador procurado = inicio;

        for (int i = 0; i < quantidade; i++) {
            if (procurado.getNome().equalsIgnoreCase(nome.trim())) {
                if (quantidade == 1) {
                    inicio = null;
                    fim = null;
                    atual = null;
                } else {
                    anterior.setProximo(procurado.getProximo());

                    if (procurado == inicio) {
                        inicio = procurado.getProximo();
                    }

                    if (procurado == fim) {
                        fim = anterior;
                    }

                    if (procurado == atual) {
                        atual = procurado.getProximo();
                    }

                    fim.setProximo(inicio);
                }

                procurado.setProximo(null);
                quantidade--;
                return true;
            }

            anterior = procurado;
            procurado = procurado.getProximo();
        }

        return false;
    }

    public boolean definirAtualNoInicio() {
        if (estaVazia()) {
            atual = null;
            return false;
        }

        atual = inicio;
        return true;
    }

    public Jogador avancar() {
        if (estaVazia() || atual == null) {
            return null;
        }

        atual = atual.getProximo();
        return atual;
    }

    public Jogador[] listar() {
        Jogador[] jogadores = new Jogador[quantidade];

        if (estaVazia()) {
            return jogadores;
        }

        Jogador auxiliar = inicio;

        for (int i = 0; i < quantidade; i++) {
            jogadores[i] = auxiliar;
            auxiliar = auxiliar.getProximo();
        }

        return jogadores;
    }

    public String percorrerCiclo() {
        if (estaVazia()) {
            return "A lista está vazia.";
        }

        StringBuilder texto = new StringBuilder();
        Jogador auxiliar = inicio;

        for (int i = 0; i < quantidade; i++) {
            texto.append(auxiliar.getNome());
            auxiliar = auxiliar.getProximo();

            if (i < quantidade - 1) {
                texto.append(" -> ");
            }
        }

        texto.append(" -> volta para ").append(inicio.getNome());
        return texto.toString();
    }

    public boolean estaCircularIntegra() {
        if (estaVazia()) {
            return inicio == null && fim == null && atual == null;
        }

        if (inicio == null || fim == null || fim.getProximo() != inicio) {
            return false;
        }

        Jogador auxiliar = inicio;

        for (int i = 0; i < quantidade; i++) {
            if (auxiliar == null) {
                return false;
            }
            auxiliar = auxiliar.getProximo();
        }

        return auxiliar == inicio;
    }

    public void limparAtual() {
        atual = null;
    }
}
