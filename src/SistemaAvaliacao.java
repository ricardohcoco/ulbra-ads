import javax.swing.JOptionPane;

public class SistemaAvaliacao {

    public static void main(String[] args) {
        // Entrada das notas
        String nota1Str = JOptionPane.showInputDialog("Digite a nota da primeira prova:");
        String nota2Str = JOptionPane.showInputDialog("Digite a nota da segunda prova:");
        String trabalhoStr = JOptionPane.showInputDialog("Digite a nota do trabalho:");

        // Conversão de String para double
        double nota1 = Double.parseDouble(nota1Str);
        double nota2 = Double.parseDouble(nota2Str);
        double trabalho = Double.parseDouble(trabalhoStr);

        // Cálculo da média
        double media = (nota1 + nota2 + trabalho) / 3;

        // Verificação de aprovação
        String situacao = (media >= 6) ? "Aprovado" : "Reprovado";

        // Exibição do resultado
        JOptionPane.showMessageDialog(null,
                "Média: " + String.format("%.2f", media) + "\nSituação: " + situacao);
    }
}

