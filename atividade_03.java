
import java.util.Scanner;

public class atividade_03{
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.println("Digite o primeiro numero:");
        Integer numero1= sc.nextInt();
        System.out.println("Digite o segundo numero:");
        Integer numero2= sc.nextInt();
        System.out.println("Digite o terceiro numero:");
        Integer numero3= sc.nextInt();
        System.out.println("Digite o quarto numero:");
        Integer numero4=sc.nextInt();

        Integer diferença= (numero1*numero2) - (numero3*numero4);

        System.err.println("A diferença entre entre os produtos são: " + diferença);




    }






}