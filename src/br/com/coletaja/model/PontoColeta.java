package br.com.coletaja.model;

public class PontoColeta {
    private String nome;
    private String endereco;
    private int avaliacao;

    public PontoColeta(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.avaliacao = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    @Override
    public String toString() {
        if (avaliacao == 0) {
            return nome + " - " + endereco + " - sem avaliacao";
        }

        return nome + " - " + endereco + " - " + avaliacao + " estrelas";
    }
}
