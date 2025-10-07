import javax.swing.JOptionPane;

public class CalculadoraAposentadoria {

    public static void main(String[] args) {
        // Entrada de dados
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a sua idade:"));
        String sexo = JOptionPane.showInputDialog("Digite o seu sexo (M/F):").toUpperCase();
        int anosContribuicao = Integer.parseInt(JOptionPane.showInputDialog("Digite os anos de contribuição:"));

        int idadeMinima = (sexo.equals("M")) ? 65 : 62;
        int contribuicaoMinima = (sexo.equals("M")) ? 35 : 30;

        String mensagem;

        // Verifica aposentadoria
        if (idade >= idadeMinima && anosContribuicao >= contribuicaoMinima) {
            mensagem = "Você já pode se aposentar!";
        } else {
            int anosParaIdade = idadeMinima - idade;
            int anosParaContribuicao = contribuicaoMinima - anosContribuicao;
            int anosFaltando = Math.max(anosParaIdade, anosParaContribuicao);

            mensagem = "Você ainda não pode se aposentar.\nFaltam aproximadamente " + anosFaltando + " anos.";
        }

        // Exibe resultado
        JOptionPane.showMessageDialog(null, mensagem);
    }
}
