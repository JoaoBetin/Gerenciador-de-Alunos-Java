import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorDeAlunos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Aluno> listAlunos = new ArrayList<>();

        int escolha = 0;
        do {
            System.out.print("-------- GERENCIADOR DE ALUNOS --------\n1- Adicionar aluno\n2- Remover aluno\n3- Editar\n4- Exibir Lista\n5- Sair\nEscolha: ");
            escolha = input.nextInt();

            input.nextLine();

            switch (escolha) {
                case 1:
                    Aluno.CadastrarAluno(listAlunos, input);
                    break;
                case 2:
                    Aluno.RemoverAluno(listAlunos, input);
                    break;
                case 3:
                    Aluno.EditarAluno(listAlunos, input);
                    break;
                case 4:
                    Aluno.ExibirLista(listAlunos);
                    break;
                default:
                    System.out.println("Saindo . . .");
                    break;
            }
        } while (escolha < 5);
    }
}