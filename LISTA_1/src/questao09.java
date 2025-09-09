import java.util.Scanner;
import java.util.Locale;
public class questao09 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double  trapezio, base_maior, base_menor, altura;
            System.out.println("Informe a valor para base maior: ");
            base_maior=entrada.nextDouble();
            System.out.println("Informe o valor para a base menor: ");
            base_menor=entrada.nextDouble();
            System.out.println("Informe o valor para a altura: ");
            altura=entrada.nextDouble();

            trapezio=((base_maior+base_menor)*altura)/2;

            System.out.println("A area do trapezio é:"+trapezio);
        }
    }
    
}
