package service;

import model.interfaces.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfesssorService {

    private List<Professor> professores = new ArrayList<>();

    public void adicionar(Professor professor) {
        professores.add(professor);
    }

    public List<Professor> listar() {
        return professores;
    }

    public Professor buscarPorNome(String nome) {
        for (Professor p : professores) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }
}

