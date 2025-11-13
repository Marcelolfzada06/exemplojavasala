package model.interfaces;

public class Cordenador extends Pessoa {
    private String setor;
    private int projetosAtivos;

    public Cordenador() {}

    public Cordenador(String nome, int idade, String cpf, String setor, int projetosAtivos) {
        super(nome, idade, cpf);
        this.setor = setor;
        this.projetosAtivos = projetosAtivos;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public int getProjetosAtivos() {
        return projetosAtivos;
    }

    public void setProjetosAtivos(int projetosAtivos) {
        this.projetosAtivos = projetosAtivos;
    }

    @Override
    public String toString() {
        return super.toString() + ", Setor: " + setor + ", Projetos Ativos: " + projetosAtivos;
    }
}

