package Logicas;

public class Our {
    public static void main(String[] args) {
        int idade = 77;
        boolean temAutorizacao = false;

        if (idade >= 18 || temAutorizacao){
            System.out.println("Pode entrar no evento");
        }else{
            System.out.println("Vaza");
        }
    }
}
