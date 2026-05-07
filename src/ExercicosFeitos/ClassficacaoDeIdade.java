package ExercicosFeitos;
public class ClassficacaoDeIdade {
    public static void main(String[] args) {

        int idade = 45;

        if (idade < 12) {
            System.out.println("Criança");
        } else if (idade > 12 && idade < 17) {
            System.out.println("Adolescente");
        } else if (idade >= 17 && idade <60) {
            System.out.println("Adulto");
        } else if (idade >= 60) {
            System.out.println("Idoso");
        }
    }
}
