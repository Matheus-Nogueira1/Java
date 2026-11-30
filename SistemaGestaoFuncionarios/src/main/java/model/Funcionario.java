package model;

import java.io.Serializable;

public class Funcionario implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nome;
    private int idade;
    private double salario;
    private Setor setor;

    public Funcionario() { }
    public Funcionario(int id, String nome, int idade, double salario, Setor setor) {
        this.id = id; this.nome = nome; this.idade = idade; this.salario = salario; this.setor = setor;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public Setor getSetor() { return setor; }
    public void setSetor(Setor setor) { this.setor = setor; }
    public double calcularBonus() { return salario * 0.10; }
    public String exibirResumo() { return id + " - " + nome; }
    public String exibirResumo(boolean detalhado) {
        if (!detalhado) return exibirResumo();
        return exibirResumo() + " | " + idade + " anos | salário R$ " + String.format("%.2f", salario)
                + " | setor: " + (setor == null ? "Sem setor" : setor.getNome())
                + " | bônus: R$ " + String.format("%.2f", calcularBonus());
    }
}
