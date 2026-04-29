package metodos;
import javax.swing.JOptionPane;

public class Funciona_sobrecarga {
    public static void main(String[] args) {
        Ficha_funcionarios funcionarios = new Ficha_funcionarios(22, 2889.09, "Giselle", "Pedagoga");
        JOptionPane.showMessageDialog(null, funcionarios.mostra_funcionarios());

        concatena_aplicacao();
    }

    public static void concatena_aplicacao(){
        Acesso_secundario a = new Acesso_secundario();
    }
}
