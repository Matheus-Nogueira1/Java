package view;

import controller.FuncionarioController;
import controller.SetorController;
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(FuncionarioController funcionarios, SetorController setores) {
        super("Sistema de Gestão de Funcionários"); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setMinimumSize(new Dimension(820,560)); setSize(980,680); setLocationRelativeTo(null);
        final PainelCadastro[] cadastro = new PainelCadastro[1];
        PainelConsulta consulta = new PainelConsulta(funcionarios, f -> { cadastro[0].carregarFuncionario(f); trocarAba.accept(0); });
        cadastro[0] = new PainelCadastro(funcionarios,setores,v -> consulta.atualizarTabela());
        JTabbedPane abas=new JTabbedPane(); abas.addTab("Cadastro",cadastro[0]); abas.addTab("Consulta",consulta); add(abas,BorderLayout.CENTER);
        JMenuBar menu=new JMenuBar(); JMenu navegacao=new JMenu("Navegação"); JMenuItem itemCadastro=new JMenuItem("Cadastro"), itemConsulta=new JMenuItem("Consulta");
        itemCadastro.addActionListener(e -> abas.setSelectedIndex(0)); itemConsulta.addActionListener(e -> { consulta.atualizarTabela(); abas.setSelectedIndex(1); });
        navegacao.add(itemCadastro); navegacao.add(itemConsulta); menu.add(navegacao); setJMenuBar(menu);
        this.trocarAba = abas::setSelectedIndex;
    }
    private java.util.function.IntConsumer trocarAba = i -> { };
}
