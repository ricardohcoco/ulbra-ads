import javax.swing.JOptionPane;

public class CalculadoraITBI {

    public static void main(String[] args) {
        // Entrada de dados via JOptionPane
        String valorTransacaoStr = JOptionPane.showInputDialog("Digite o valor de transação do imóvel:");
        String valorVenalStr = JOptionPane.showInputDialog("Digite o valor venal do imóvel:");
        String percentualITBIStr = JOptionPane.showInputDialog("Digite a porcentagem do ITBI:");

        // Conversão de Strings para double
        double valorTransacao = Double.parseDouble(valorTransacaoStr);
        double valorVenal = Double.parseDouble(valorVenalStr);
        double percentualITBI = Double.parseDouble(percentualITBIStr);

        // Determinar o maior valor entre valor de transação e valor venal
        double baseCalculo = Math.max(valorTransacao, valorVenal);

        // Cálculo do ITBI
        double valorITBI = baseCalculo * (percentualITBI / 100);

        // Exibir resultado
        JOptionPane.showMessageDialog(null, "O valor do ITBI é: R$ " + String.format("%.2f", valorITBI));
    }
}
