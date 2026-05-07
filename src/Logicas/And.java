package Logicas;

public class And {
    public static void main(String[] args) {

        int idade = 15;
        boolean temCarteira = true;

        if (idade >= 18 && temCarteira) {
            System.out.println("Pode Dirigir");
        }else{
            System.out.println("Pode não man");
        }
    }
}