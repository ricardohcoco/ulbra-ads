import java.util.Scanner;

public class CalculadoraDesconto {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Entrada do valor do produto
            System.out.print("Digite o valor do produto: R$ ");
            double valorProduto = scanner.nextDouble();

            // Entrada da porcentagem de desconto
            System.out.print("Digite a porcentagem de desconto: ");
            double descontoPercentual = scanner.nextDouble();

            // Cálculo do valor do desconto
            double valorDesconto = valorProduto * (descontoPercentual / 100);

            // Cálculo do preço final após desconto
            double precoFinal = valorProduto - valorDesconto;

            // Exibição dos resultados
            System.out.println("Valor do desconto: R$ " + String.format("%.2f", valorDesconto));
            System.out.println("Preço final do produto: R$ " + String.format("%.2f", precoFinal));

            scanner.close();
        }
}
