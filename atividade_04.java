
import java.util.Scanner;

public class atividade_04{
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.println("Digite o seu numero:");
        Integer numero= sc.nextInt();

        System.out.println("Digite o numero de horas trabalhadas:");
        float horas= sc.nextFloat();

        System.out.println("Digite o valor de trabalho/hora:");
        float valor= sc.nextFloat();

        float valor_tabalho= valor*horas;

        System.err.println("O seu numero é " + numero + " .E o valor de suas horas trabalhadas é de " + valor_tabalho);
    }

}