import controller.FuncionarioController;
import controller.SetorController;
import model.Setor;
import view.TelaPrincipal;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SetorController setores=new SetorController();
            setores.cadastrarSetor(new Setor(1,"Administrativo","Rotinas administrativas"));
            setores.cadastrarSetor(new Setor(2,"Tecnologia","Desenvolvimento e suporte"));
            setores.cadastrarSetor(new Setor(3,"Recursos Humanos","Gestão de pessoas"));
            new TelaPrincipal(new FuncionarioController(setores),setores).setVisible(true);
        });
    }
}
