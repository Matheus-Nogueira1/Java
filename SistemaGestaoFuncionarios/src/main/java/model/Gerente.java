package model;

public class Gerente extends Funcionario {
    private static final long serialVersionUID = 1L;
    private double percentualBonus;

    public Gerente() { super(); }
    public Gerente(int id, String nome, int idade, double salario, Setor setor, double percentualBonus) {
        super(id, nome, idade, salario, setor);
        this.percentualBonus = percentualBonus;
    }
    public double getPercentualBonus() { return percentualBonus; }
    public void setPercentualBonus(double percentualBonus) { this.percentualBonus = percentualBonus; }
    @Override public double calcularBonus() { return getSalario() * percentualBonus / 100.0; }
}
