package modelo;

public class Jogador {
    private final String nome;
    private Jogador proximo;

    public Jogador(String nome) {
        this.nome = nome;
        this.proximo = null;
    }

    public String getNome() {
        return nome;
    }

    public Jogador getProximo() {
        return proximo;
    }

    public void setProximo(Jogador proximo) {
        this.proximo = proximo;
    }
}
