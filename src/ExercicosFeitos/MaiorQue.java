package ExercicosFeitos;
import java.sql.SQLOutput;
import java.util.Scanner;

public class MaiorQue {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.println("Digite um número: ");
    int A = entrada.nextInt();

    System.out.println("Agora, outro número: ");
    int B = entrada.nextInt();

    if(A > B) {
        System.out.println(+A + " é MAIOR");

    }else{
        System.out.println(+B+ " é o maior");

    }



    }
}
