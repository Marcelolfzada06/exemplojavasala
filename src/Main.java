import controller.ProfessorController;

public class Main {
    public static void main(String[] args) {

        ProfessorController controller = new ProfessorController();

        controller.criarProfessor("Marcos", 40, "12345678900", 5000, "Matemática");
        controller.criarProfessor("Paula", 35, "98765432100", 6200, "Física");

        System.out.println("Lista de Professores:");
        controller.listarProfessores();

        System.out.println("\nBusca:");
        controller.buscarProfessor("Paula");
    }
}
