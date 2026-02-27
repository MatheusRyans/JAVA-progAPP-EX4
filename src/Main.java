import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Aluno[] alunos = new Aluno[5];

        for(int i = 0; i < alunos.length; i++){
            alunos[i] = new Aluno();
            System.out.println("Digite o nome do aluno: ");
            String name = sc.nextLine();
            System.out.println("Digite a matricula do aluno: ");
            String matricula = sc.nextLine();
            System.out.println("Digite a idade do aluno: ");
            int age = sc.nextInt();

            alunos[i].setName(name);
            alunos[i].setAge(age);
            alunos[i].setMatricula(matricula);
            sc.nextLine();

        }

        for (int i = 0; i < alunos.length; i++){
            System.out.println("NOME: " + alunos[i].getName() + "\n" +
                                "IDADE: " + alunos[i].getAge() + "\n" +
                                "MATRICULA:" + alunos[i].getMatricula() + "\n");
        }

        sc.close();
    }
}