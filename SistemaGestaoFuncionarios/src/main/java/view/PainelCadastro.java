package view;

import controller.FuncionarioController;
import controller.SetorController;
import model.Funcionario;
import model.Gerente;
import model.Setor;
import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class PainelCadastro extends JPanel {
    private final FuncionarioController funcionarios;
    private final SetorController setores;
    private final Consumer<Void> aoAlterar;
    private final JTextField txtNome = new JTextField(22), txtIdade = new JTextField(8), txtSalario = new JTextField(12), txtBonus = new JTextField(8);
    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Funcionário", "Gerente"});
    private final JComboBox<Setor> cmbSetor = new JComboBox<>();
    private final JLabel lblId = new JLabel("Novo cadastro");
    private int idSelecionado = -1;

    public PainelCadastro(FuncionarioController funcionarios, SetorController setores, Consumer<Void> aoAlterar) {
        this.funcionarios = funcionarios; this.setores = setores; this.aoAlterar = aoAlterar;
        setLayout(new BorderLayout(12, 12)); setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));
        JLabel titulo = new JLabel("Cadastro de funcionário", SwingConstants.LEFT); titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        add(titulo, BorderLayout.NORTH);
        JPanel campos = new JPanel(new GridBagLayout()); GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8); c.fill = GridBagConstraints.HORIZONTAL; c.anchor = GridBagConstraints.WEST;
        int linha = 0;
        adicionar(campos,c,linha++,"Registro",lblId); adicionar(campos,c,linha++,"Nome",txtNome); adicionar(campos,c,linha++,"Idade",txtIdade);
        adicionar(campos,c,linha++,"Salário (R$)",txtSalario); adicionar(campos,c,linha++,"Tipo",cmbTipo); adicionar(campos,c,linha++,"Setor",cmbSetor);
        adicionar(campos,c,linha++,"Bônus do gerente (%)",txtBonus);
        cmbTipo.addActionListener(e -> atualizarCampoBonus());
        for (Setor s : setores.listarSetores()) cmbSetor.addItem(s);
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JButton cadastrar = new JButton("Cadastrar"), atualizar = new JButton("Atualizar"), excluir = new JButton("Excluir"), limpar = new JButton("Limpar");
        botoes.add(cadastrar); botoes.add(atualizar); botoes.add(excluir); botoes.add(limpar);
        cadastrar.addActionListener(e -> executar(() -> {
            lerFormulario(-1); limparFormulario(); JOptionPane.showMessageDialog(this,"Funcionário cadastrado com sucesso."); aoAlterar.accept(null);
        }));
        atualizar.addActionListener(e -> executar(() -> {
            if (idSelecionado < 0) throw new IllegalArgumentException("Selecione um funcionário na tabela de consulta.");
            lerFormulario(idSelecionado); JOptionPane.showMessageDialog(this,"Cadastro atualizado."); aoAlterar.accept(null);
        }));
        excluir.addActionListener(e -> {
            if (idSelecionado < 0) { erro("Selecione um funcionário na tabela de consulta."); return; }
            if (JOptionPane.showConfirmDialog(this,"Excluir este funcionário?","Confirmar exclusão",JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                executar(() -> { funcionarios.excluirFuncionario(idSelecionado); limparFormulario(); aoAlterar.accept(null); JOptionPane.showMessageDialog(this,"Funcionário excluído."); });
            }
        });
        limpar.addActionListener(e -> limparFormulario());
        JPanel centro = new JPanel(new BorderLayout()); centro.add(campos,BorderLayout.NORTH); centro.add(botoes,BorderLayout.CENTER); add(centro,BorderLayout.CENTER);
        atualizarCampoBonus();
    }
    private void adicionar(JPanel p, GridBagConstraints c, int linha, String rotulo, Component campo) {
        c.gridy=linha; c.gridx=0; c.weightx=0; p.add(new JLabel(rotulo+":"),c); c.gridx=1; c.weightx=1; p.add(campo,c);
    }
    private void atualizarCampoBonus() { boolean gerente = "Gerente".equals(cmbTipo.getSelectedItem()); txtBonus.setEnabled(gerente); if (!gerente) txtBonus.setText(""); }
    private void executar(Runnable acao) { try { acao.run(); } catch (IllegalArgumentException | IllegalStateException ex) { erro(ex.getMessage()); } }
    private void erro(String mensagem) { JOptionPane.showMessageDialog(this,mensagem,"Atenção",JOptionPane.WARNING_MESSAGE); }
    private void lerFormulario(int id) {
        try {
            String nome=txtNome.getText(); int idade=Integer.parseInt(txtIdade.getText().trim());
            double salario=Double.parseDouble(txtSalario.getText().trim().replace(',','.')); Setor setor=(Setor)cmbSetor.getSelectedItem();
            boolean gerente="Gerente".equals(cmbTipo.getSelectedItem()); Double bonus=gerente?Double.parseDouble(txtBonus.getText().trim().replace(',','.')):null;
            if (id < 0) {
                if (gerente) funcionarios.cadastrarFuncionario(nome,idade,salario,setor,bonus);
                else funcionarios.cadastrarFuncionario(nome,idade,salario,setor);
            }
            else funcionarios.atualizarFuncionario(id,nome,idade,salario,setor,bonus);
        } catch (NumberFormatException ex) { throw new IllegalArgumentException("Informe idade, salário e bônus usando números válidos."); }
    }
    public void carregarFuncionario(Funcionario f) {
        idSelecionado=f.getId(); lblId.setText("ID " + f.getId()); txtNome.setText(f.getNome()); txtIdade.setText(String.valueOf(f.getIdade()));
        txtSalario.setText(String.valueOf(f.getSalario())); cmbTipo.setSelectedItem(f instanceof Gerente?"Gerente":"Funcionário"); cmbSetor.setSelectedItem(f.getSetor());
        txtBonus.setText(f instanceof Gerente g?String.valueOf(g.getPercentualBonus()):"");
    }
    private void limparFormulario() {
        idSelecionado=-1; lblId.setText("Novo cadastro"); txtNome.setText(""); txtIdade.setText(""); txtSalario.setText(""); txtBonus.setText(""); cmbTipo.setSelectedIndex(0); atualizarCampoBonus(); txtNome.requestFocus();
    }
}
