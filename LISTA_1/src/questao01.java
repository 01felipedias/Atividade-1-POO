import java.util.Scanner;
public class questao01 {
    public static void main(String[] args) throws Exception {
        try (Scanner entrada = new Scanner(System.in)) {
            float media=0;
   for (int i=0; i<=3; i++){
            System.out.print("DIGITE UMA NOTA");
            media +=entrada.nextFloat();
   }
   media/=4;
            System.out.print("A media é "+media);
        }
    }
}
