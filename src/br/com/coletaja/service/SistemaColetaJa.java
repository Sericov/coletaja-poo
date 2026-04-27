package br.com.coletaja.service;

import java.util.ArrayList;

import br.com.coletaja.model.Material;
import br.com.coletaja.model.PontoColeta;

public class SistemaColetaJa {
    private ArrayList<Material> materiais;
    private ArrayList<PontoColeta> pontos;

    public SistemaColetaJa() {
        this.materiais = new ArrayList<>();
        this.pontos = new ArrayList<>();
    }

    public ArrayList<Material> getMateriais() {
        return materiais;
    }

    public void setMateriais(ArrayList<Material> materiais) {
        this.materiais = materiais;
    }

    public ArrayList<PontoColeta> getPontos() {
        return pontos;
    }

    public void setPontos(ArrayList<PontoColeta> pontos) {
        this.pontos = pontos;
    }

    public void cadastrarMaterial(String nome) {
        Material material = new Material(nome);
        materiais.add(material);
    }

    public void cadastrarPonto(String nome, String endereco) {
        PontoColeta ponto = new PontoColeta(nome, endereco);
        pontos.add(ponto);
    }

    public ArrayList<PontoColeta> buscarPontosPorEndereco(String endereco) {
        ArrayList<PontoColeta> encontrados = new ArrayList<>();

        for (PontoColeta ponto : pontos) {
            if (ponto.getEndereco().toLowerCase().contains(endereco.toLowerCase())) {
                encontrados.add(ponto);
            }
        }

        return encontrados;
    }

    public boolean avaliarPonto(int indice, int avaliacao) {
        if (indice < 0 || indice >= pontos.size()) {
            return false;
        }

        if (avaliacao < 1 || avaliacao > 5) {
            return false;
        }

        pontos.get(indice).setAvaliacao(avaliacao);
        return true;
    }
}
