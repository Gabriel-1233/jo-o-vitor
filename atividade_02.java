import java.util.Scanner;

public class atividade_02{
    public static void main (String[] args){

        //input/aparecer no teminal ou tela
        Scanner sc= new Scanner(System.in);

        //pedindo o raio/numero ao usuario
        System.out.println("Digite o raio do circulo:");

        // declarando
        double raio=sc.nextDouble();
        double pi = 3.14159;
        double quadrado =Math.pow(raio,2);

        double area = pi*quadrado;

        //imprimimdo na tela
        System.err.println("A aréa do circulo é de: " + area);
    }

}
