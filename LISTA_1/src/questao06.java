import java.util.Locale;
import java.util.Scanner;
public class questao06 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        try( Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            float volume, comprimento, largura, altura;
            System.out.println("Informe o comprimento:");
            comprimento=entrada.nextFloat();
            System.out.println("Informe a largura: ");
            largura=entrada.nextFloat();
            System.out.println("Informe a altura: ");
            altura=entrada.nextFloat();
            volume=comprimento*largura*altura;

            System.out.println("o volume da caixa retangular é: "+volume);
        }
        
    }
}
