package controller;

import service.ProfesssorService;
import model.interfaces.Professor;

public class ProfessorController {

    private ProfesssorService service = new ProfesssorService();

    public void criarProfessor(String nome, int idade, String cpf, double salario, String disciplina) {
        Professor professor = new Professor(nome, idade, cpf, salario, disciplina);
        service.adicionar(professor);
    }

    public void listarProfessores() {
        for (Professor p : service.listar()) {
            System.out.println(p);
        }
    }

    public void buscarProfessor(String nome) {
        Professor encontrado = service.buscarPorNome(nome);
        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Professor não encontrado.");
        }
    }
}
