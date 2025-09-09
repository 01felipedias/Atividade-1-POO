import java.util.Locale;
import java.util.Scanner;

public class questao05 {

    /**
     * @param args
     */
    @SuppressWarnings("unused")
    public static void main(String[] args) {
      try (Scanner entrada = new Scanner(System.in).useLocale(Locale.US)) {
            
            float preco_produto,percento_desconto, valor_desconto, novo_preco_produto;
            System.out.println("Informe o preço do produto:");
            preco_produto=entrada.nextFloat();
            System.out.println("Qual o valor do desconto a ser aplicado?: ");
            percento_desconto=entrada.nextFloat();

            valor_desconto=preco_produto*(percento_desconto/100);
                novo_preco_produto=preco_produto-valor_desconto;

        System.out.println("O valor do produto com desconto é: "+novo_preco_produto+":e o desconto que foi aplicado: "+valor_desconto);
            
            
    }
        }
}