import java.util.Scanner;
public class questao02 {
    /**
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        try (Scanner entrada = new Scanner(System.in)) {
            float area, base, altura;
     System.out.print("Informe a base ");
     base=entrada.nextFloat();
     System.out.print("Informe a altura ");
     altura=entrada.nextFloat();
            
            area=(base*altura)/2;
    System.out.print("a area do triangulo é:"+area);
        }
    }

        
}

