import java.util.Scanner;

public class questao03 {

    public static void main(String[] args) {
        try(Scanner entrada = new Scanner(System.in)){
            float valor_reais, conversao, cotacao_dolar;
            System.out.println("Digite um valor em reais:");
            valor_reais=entrada.nextFloat();
            System.out.println("Digite um valor da cotação do dolar:");
            cotacao_dolar=entrada.nextFloat();

            conversao=(valor_reais/cotacao_dolar);
        System.out.println("O valor da conversão de "+valor_reais+" rais para dolaer é:"+conversao);

        }
    }
}