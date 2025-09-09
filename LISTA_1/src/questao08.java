import java.util.Locale;
import java.util.Scanner;
public class questao08 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double  c, f;
            System.out.println("Informe a temperatura em graus Fahrenheit");
            f=entrada.nextFloat();

            c=(f-32)*(5f/9f);

            System.out.println("a temperatura em graus celsius:"+c);
        }
    }
}
