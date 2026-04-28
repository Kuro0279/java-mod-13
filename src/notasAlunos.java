import com.aluno.entity.Aluno;

import java.util.Scanner;

public class notasAlunos {
    public static void main(String[] args) {
        Scanner ipt = new Scanner(System.in);

        System.out.println("Quantos alunos serão cadastrados?");
        int quantidadeAlunos = ipt.nextInt();

        System.out.println("Quantas provas cada aluno fez?");
        int quantidadeProvas = ipt.nextInt();

        Aluno[] alunos = new Aluno[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos; i++) {
            ipt.nextLine();

            System.out.println("Qual o nome do aluno " + (i+1) + "?");
            String nome = ipt.nextLine();

            alunos[i] = new Aluno(nome, quantidadeProvas);

            for (int j = 0; j < quantidadeProvas; j++) {
                int nota;
                do {
                    System.out.println("Digite a nota " + (j + 1) + " (apenas de 0 a 10)");
                    nota = ipt.nextInt();
                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida, por favor, insira novamente!");
                    }
                } while (nota < 0 || nota > 10);
                alunos[i].setNota(j, nota);
            }
        }
        System.out.println("\nResultados do ano letivo:");
        for (Aluno aluno : alunos) {
            aluno.exibirDados();
        }
        ipt.close();
    }
}
