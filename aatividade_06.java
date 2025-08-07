import java.util.Scanner;

public class aatividade_06{
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);

        System.out.println("Digite o primerio numero:");
        double A=sc.nextFloat();

        System.out.println("Digite o segundo numero:");
        double B=sc.nextFloat();

        System.out.println("Digite o terceiro numero:");
        double C=sc.nextFloat();

        double quadrado_A=Math.pow(A,2);
        double quadrado_B=Math.pow(C,2);
        double quadrado_C=Math.pow(C,2);

        double triangulo= quadrado_A*C;
        double circulo= quadrado_C* 3.14159;
        double trapezio= (quadrado_A*quadrado_B)*C;
        double quadrado= B;
        double retangulo= A*B;

        System.err.println("A aréa do triangulo: " + triangulo);
        System.err.println("A aréa do circulo: " + circulo);
        System.err.println("A aréa do trapezio: " + trapezio);
        System.err.println("A aréa do quadrado: " + quadrado);
        System.err.println("A aréa do retangulo: " + retangulo);
    }

}
