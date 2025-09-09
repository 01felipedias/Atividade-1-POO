import java.util.Scanner;
import java.util.Locale;
public class questao10 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        try(Scanner entrada= new Scanner(System.in).useLocale(Locale.US)){
            double distancia, tempo, velocidade, combustivel_usado;
            System.out.println("Quanto tempo levou:");
            tempo=entrada.nextDouble();
            System.out.println("Qual a velociade você andou: ");
            velocidade=entrada.nextDouble();

            distancia=tempo*velocidade;
            combustivel_usado=distancia/16;
            System.out.println("A quantidade de combustivel que foi usada na viagem: "+combustivel_usado+":e a quantidade de quilometros percorrido nessa viagem foi de:"+distancia);

        }
    }
}
