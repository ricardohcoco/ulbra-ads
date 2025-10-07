import javax.swing.JOptionPane;

public class GeradorTabuada {

    public static void main(String[] args) {
        // Entrada do número
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para ver a tabuada:"));

        // Construção da tabuada
        StringBuilder tabuada = new StringBuilder("Tabuada de " + numero + ":\n");
        for (int i = 1; i <= 10; i++) {
            tabuada.append(numero).append(" x ").append(i).append(" = ").append(numero * i).append("\n");
        }

        // Exibição da tabuada
        JOptionPane.showMessageDialog(null, tabuada.toString());
    }
}
