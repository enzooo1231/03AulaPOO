import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Aluno oi = new Aluno();

        System.out.println("Digite o rm");
        oi.rm = sc.nextInt();

        System.out.println("Digite o nome");
        oi.nome = sc.next();

        System.out.println("Digite o curso");
        oi.curso = sc.next();

        System.out.println("Digite a nota: ");
        oi.nota1 = sc.nextDouble();

        System.out.println("Digite a nota: ");
        oi.nota2 = sc.nextDouble();

        System.out.println(oi.curso);
        System.out.println(oi.rm);
        System.out.println(oi.nome);

        System.out.println(oi.media());
        System.out.println(oi.situacao());

    }
}
