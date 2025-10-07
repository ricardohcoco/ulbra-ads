import javax.swing.JOptionPane;

public class SistemaLogin {

    public static void main(String[] args) {
        String usuarioCorreto = "java8";
        String senhaCorreta = "java8";
        int tentativas = 3;
        boolean acessoConcedido = false;

        for (int i = 1; i <= tentativas; i++) {
            String usuario = JOptionPane.showInputDialog("Digite o login:");
            String senha = JOptionPane.showInputDialog("Digite a senha:");

            if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
                acessoConcedido = true;
                break;
            } else {
                int tentativasRestantes = tentativas - i;
                if (tentativasRestantes > 0) {
                    JOptionPane.showMessageDialog(null, "Login ou senha incorretos. Tentativas restantes: " + tentativasRestantes);
                } else {
                    JOptionPane.showMessageDialog(null, "Você excedeu o número de tentativas. Acesso bloqueado.");
                }
            }
        }
    }
}
