
import java.util.Scanner;

public class atividade_1{
    public static void main(String[] args) {
        
    Scanner sc= new Scanner(System.in);

    System.out.println("Digite o primeiro numero:");
    Integer numero1= sc.nextInt();

    System.out.println("Digite o segundo numero:");
    Integer numero2= sc.nextInt();

    Integer soma= numero1 + numero2;

    System.err.println("A soma do primeiro numero " + numero1 + "e do segundo numero " + numero2 + " levou a um resultado " + soma);

    }

}