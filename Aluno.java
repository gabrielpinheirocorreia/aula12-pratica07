
public class Aluno {

    private String nome;
    private int matricula;
    private double nota1;
    private double nota2;
    private double notaTrabalho;

    public Aluno(String nome, int matricula, double nota1, double nota2, double notaTrabalho) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaTrabalho = notaTrabalho;
    }

    public double calcularMedia() {
        return (nota1 + nota2 + notaTrabalho) / 3;
    }

    public void verificaSituacao() {
        double media = calcularMedia();

        System.out.println("Aluno: " + nome + " - Matrícula: " + matricula);
        if (media >= 7) {
            System.out.println("Aluno aprovado com média: " + media);
        } else if (media >= 5) {
            System.out.println("Aluno em recuperação com média: " + media);
        } else {
            System.out.println("Aluno reprovado com média: " + media);
        }
    }
}
