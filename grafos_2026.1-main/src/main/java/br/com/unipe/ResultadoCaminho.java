package br.com.unipe;

import java.util.List;

public class ResultadoCaminho{
    private List<String> caminho;
    private int custo ;

    public ResultadoCaminho(List<String> caminho, int custo) {
        this.caminho = caminho;
        this.custo = custo;

    }

    public List<String> getCaminho(){
        return caminho;
    }

    public int getCusto(){
        return custo;
    }

}