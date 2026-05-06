
public class TesteAluno {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João", 220045, 8.5, 7.0, 9.0);
        Aluno aluno2 = new Aluno("Maria", 220564, 6.0, 5.5, 7.5);

        System.out.println("Situação dos alunos:");

        aluno1.verificaSituacao();
        aluno2.verificaSituacao();
    }
}
