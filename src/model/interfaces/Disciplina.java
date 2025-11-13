package model.interfaces;

import enums.Classificacao;

public class Disciplina {
    private String nome;
    private int cargaHoraria;
    private Classificacao classificacao;

    public Disciplina() {}

    public Disciplina(String nome, int cargaHoraria, Classificacao classificacao) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.classificacao = classificacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Classificacao getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(Classificacao classificacao) {
        this.classificacao = classificacao;
    }

    @Override
    public String toString() {
        return "Disciplina: " + nome + ", Carga Horária: " + cargaHoraria +
                ", Classificação: " + classificacao;
    }
}

