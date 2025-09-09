import java.util.Locale;
import java.util.Scanner;
public class questao04 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in).useLocale(Locale.US)) {
            
            float peso, altura, imc;
            System.out.println("informe o seu peso:");
            peso=entrada.nextFloat();
            System.out.println("iforme a sua altura:");
            altura=entrada.nextFloat();

            imc=peso/(altura*altura);

            System.out.println("o seu indici de massa:"+imc);
            
        }
        
    }
}
