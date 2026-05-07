package ExercicosFeitos;
import java.util.Scanner;

public class Motivacao {
    public static void main(String[] args) {
        Scanner nome = new Scanner(System.in);

        System.out.println("Qual é o seu nome? ");
            String A = nome.next();
        System.out.println("Tenha um ótimo dia, " +A+ " !");
    }
}
