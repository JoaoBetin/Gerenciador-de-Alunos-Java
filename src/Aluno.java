import java.util.ArrayList;
import java.util.Scanner;

public class Aluno {
    String nome;
    int ra;
    float notaParcial;
    float notaFinal;
    float media;

    public Aluno(String nome, int ra, float notaParcial, float notaFinal, float media){
        this.nome = nome;
        this.notaFinal = notaFinal;
        this.notaParcial = notaParcial;
        this.media = media;
        this.ra = ra;
    }

    public static void CadastrarAluno(ArrayList<Aluno> alunos, Scanner input){
        System.out.print("Nome do novo aluno: ");
        String nome = input.nextLine();
        System.out.print("RA do novo aluno: ");
        int ra = input.nextInt();
        System.out.print("Nota parcial: ");
        float notaParcial = input.nextFloat();
        System.out.print("Nota final: ");
        float notaFinal = input.nextFloat();

        float media = (notaParcial + notaFinal) / 2;

        System.out.println("Aluno cadastrado com sucesso!");

        alunos.add(new Aluno(nome, ra, notaParcial, notaFinal, media));
    }

    public static void RemoverAluno(ArrayList<Aluno> alunos, Scanner input){
        if(alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado!");
            return;
        }

        System.out.print("RA do aluno que deseja remover: ");
        int raRemover = input.nextInt();

        for(Aluno aux : alunos){
            if(aux.ra == raRemover) {
                alunos.remove(aux);
                System.out.println("Aluno removido com sucesso!");
                return;
            }
        }

        System.out.println("Aluno nao encontrado!");
    }

    public static void EditarAluno(ArrayList<Aluno> alunos, Scanner input){
        if(alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado!");
            return;
        }

        System.out.print("RA que deseja editar: ");
        int raEditar = input.nextInt();

        input.nextLine();

        for(Aluno aux : alunos){
            if(aux.ra == raEditar){
                System.out.print("Novo nome do RA " + raEditar + ": ");
                aux.nome = input.nextLine();
                System.out.print("Nova nota parcial: ");
                aux.notaParcial = input.nextFloat();
                System.out.print("Nova nota final: ");
                aux.notaFinal = input.nextFloat();

                System.out.println("Aluno alterado com sucesso!");
                return;
            }
        }

        System.out.println("Aluno nao encontrado");
    }

    public static void ExibirLista(ArrayList<Aluno> alunos){
        if(alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado!");
            return;
        }

        for(Aluno aux : alunos){
            System.out.println("Nome: " + aux.nome + " RA: " + aux.ra + " Nota parcial: " + aux.notaParcial + " Nota Final: " + aux.notaFinal + " Media: " + aux.media);
        }
    }

}