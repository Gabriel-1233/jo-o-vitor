
import java.util.Scanner;

public class atividade_05{
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Digite a quantidade de produtos adquiridos:");
        float quantidade= sc.nextFloat();

        System.out.println("Digite o código do produto:");
        Integer numero= sc.nextInt();

        System.out.println("Digite o valor do produto:");
        float valor= sc.nextFloat();

        System.out.println("Digite a quantidade do segundo produto adquirido:");
        float quantidade2= sc.nextFloat();

        System.out.println("Digite o código do produto:");
        Integer numero2= sc.nextInt();

        System.out.println("Digite o valor do produto:");
        float valor2= sc.nextFloat();

        float valor_pagar= valor*quantidade;
        float valor_pagar2= valor2*quantidade2;
        float total_pagar=valor_pagar+valor_pagar2;

        System.err.println("O total a pagar pelo primeiro produto é de: " + valor_pagar);
        System.err.println("O total a pagar pelo segundo produto é de: " + valor_pagar2);
        System.err.println("O total a pagar pelos dois produtos é de: " + total_pagar);
    }



}