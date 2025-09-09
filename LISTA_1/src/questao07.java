import java.util.Locale;
import java.util.Scanner;
public class questao07 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            float prestacao, valor, taxa, tempo;
            System.out.println("Qual o valor da prestação:");
            valor=entrada.nextFloat();
            System.out.println("Tempo de atraso da prestação:");
            tempo=entrada.nextFloat();
            System.out.println("A taxa a ser cobrado:");
            taxa=entrada.nextFloat();

            prestacao=valor+(valor*(taxa/100)*tempo);

            System.out.println("Prestação em atraso:"+prestacao);
        }
    }
}
