import javax.swing.JOptionPane;

public class CircuitoResistencia {

    public static void main(String[] args) {
        // Entrada das resistências
        double r1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da resistência R1 :"));
        double r2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da resistência R2 :"));
        double r3 = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da resistência R3 :"));
        double r4 = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da resistência R4 :"));

        // Cálculo da resistência equivalente (série)
        double resistenciaEquivalente = r1 + r2 + r3 + r4;

        // Determinar a maior e a menor resistência
        double maior = Math.max(Math.max(r1, r2), Math.max(r3, r4));
        double menor = Math.min(Math.min(r1, r2), Math.min(r3, r4));

        // Exibir resultados
        String mensagem = "Resistência equivalente: " + String.format("%.2f", resistenciaEquivalente) +
                " Maior resistência: " + String.format("%.2f", maior)  +
                " Menor resistência: " + String.format("%.2f", menor) ;

        JOptionPane.showMessageDialog(null, mensagem);
    }
}

