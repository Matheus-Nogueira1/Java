package view;

import controller.FuncionarioController;
import model.Funcionario;
import model.Gerente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.function.Consumer;

public class PainelConsulta extends JPanel {
    private final FuncionarioController controller;
    private final Consumer<Funcionario> aoSelecionar;
    private final DefaultTableModel modelo = new DefaultTableModel(new Object[]{"ID","Nome","Idade","Salário","Tipo","Setor","Bônus"},0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable tabela = new JTable(modelo);
    public PainelConsulta(FuncionarioController controller, Consumer<Funcionario> aoSelecionar) {
        this.controller=controller; this.aoSelecionar=aoSelecionar; setLayout(new BorderLayout(10,10)); setBorder(BorderFactory.createEmptyBorder(22,28,22,28));
        JLabel titulo=new JLabel("Consulta de funcionários"); titulo.setFont(titulo.getFont().deriveFont(Font.BOLD,20f));
        JButton consultar=new JButton("Atualizar consulta"); consultar.addActionListener(e -> atualizarTabela());
        JPanel topo=new JPanel(new BorderLayout()); topo.add(titulo,BorderLayout.WEST); topo.add(consultar,BorderLayout.EAST); add(topo,BorderLayout.NORTH);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); tabela.setRowHeight(26); tabela.setAutoCreateRowSorter(true);
        tabela.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) carregarSelecionado(); });
        add(new JScrollPane(tabela),BorderLayout.CENTER); add(new JLabel("Selecione uma linha para carregar o cadastro na tela de edição."),BorderLayout.SOUTH);
        atualizarTabela();
    }
    public void atualizarTabela() {
        modelo.setRowCount(0);
        for (Funcionario f:controller.listarFuncionarios()) {
            String tipo=f instanceof Gerente?"Gerente":"Funcionário";
            modelo.addRow(new Object[]{f.getId(),f.getNome(),f.getIdade(),String.format("R$ %.2f",f.getSalario()),tipo,
                    f.getSetor()==null?"—":f.getSetor().getNome(),String.format("R$ %.2f",f.calcularBonus())});
        }
    }
    private void carregarSelecionado() {
        int linha=tabela.getSelectedRow(); if (linha<0) return;
        int modelRow=tabela.convertRowIndexToModel(linha); int id=(int)modelo.getValueAt(modelRow,0);
        Funcionario f=controller.buscarFuncionarioPorId(id); if (f!=null) aoSelecionar.accept(f);
    }
}
