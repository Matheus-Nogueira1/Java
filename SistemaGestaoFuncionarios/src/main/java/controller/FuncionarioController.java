package controller;

import model.Funcionario;
import model.Gerente;
import model.Setor;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioController {
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    private final SetorController setorController;
    private final Path arquivo = Paths.get(System.getProperty("user.home"), ".gestao-funcionarios", "funcionarios.dat");
    private int proximoId = 1;

    public FuncionarioController(SetorController setorController) {
        this.setorController = setorController;
        carregar();
    }
    public Funcionario cadastrarFuncionario(String nome, int idade, double salario, Setor setor) {
        return cadastrarFuncionario(nome, idade, salario, setor, null);
    }
    public Funcionario cadastrarFuncionario(String nome, int idade, double salario, Setor setor, Double percentualBonus) {
        validar(nome, idade, salario, setor);
        if (percentualBonus != null && (!Double.isFinite(percentualBonus) || percentualBonus < 0 || percentualBonus > 100)) throw new IllegalArgumentException("O bônus deve estar entre 0 e 100%.");
        Funcionario f = percentualBonus != null
                ? new Gerente(proximoId++, nome.trim(), idade, salario, setor, percentualBonus)
                : new Funcionario(proximoId++, nome.trim(), idade, salario, setor);
        funcionarios.add(f); salvar(); return f;
    }
    private void validar(String nome, int idade, double salario, Setor setor) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Informe o nome.");
        if (idade < 18 || idade > 120) throw new IllegalArgumentException("A idade deve estar entre 18 e 120 anos.");
        if (!Double.isFinite(salario) || salario < 0) throw new IllegalArgumentException("O salário deve ser um valor válido e não negativo.");
        if (setor == null || setorController.buscarSetorPorId(setor.getId()) == null) throw new IllegalArgumentException("Selecione um setor válido.");
    }
    public List<Funcionario> listarFuncionarios() { return new ArrayList<>(funcionarios); }
    public Funcionario buscarFuncionarioPorId(int id) { return funcionarios.stream().filter(f -> f.getId() == id).findFirst().orElse(null); }
    public boolean atualizarFuncionario(int id, String nome, int idade, double salario, Setor setor, Double percentualBonus) {
        Funcionario atual = buscarFuncionarioPorId(id);
        if (atual == null) return false;
        validar(nome, idade, salario, setor);
        if (percentualBonus != null && (!Double.isFinite(percentualBonus) || percentualBonus < 0 || percentualBonus > 100))
            throw new IllegalArgumentException("O bônus deve estar entre 0 e 100%.");
        if (percentualBonus != null && !(atual instanceof Gerente)) {
            int i = funcionarios.indexOf(atual);
            atual = new Gerente(id, nome.trim(), idade, salario, setor, percentualBonus);
            funcionarios.set(i, atual);
        } else if (percentualBonus == null && atual instanceof Gerente) {
            int i = funcionarios.indexOf(atual);
            atual = new Funcionario(id, nome.trim(), idade, salario, setor);
            funcionarios.set(i, atual);
        } else {
            atual.setNome(nome.trim()); atual.setIdade(idade); atual.setSalario(salario); atual.setSetor(setor);
            if (atual instanceof Gerente gerente) gerente.setPercentualBonus(percentualBonus == null ? 0 : percentualBonus);
        }
        salvar(); return true;
    }
    public boolean excluirFuncionario(int id) { boolean removido = funcionarios.removeIf(f -> f.getId() == id); if (removido) salvar(); return removido; }
    private void salvar() {
        try {
            Files.createDirectories(arquivo.getParent());
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo))) { out.writeObject(funcionarios); }
        } catch (IOException e) { throw new IllegalStateException("Não foi possível salvar os dados: " + e.getMessage(), e); }
    }
    @SuppressWarnings("unchecked") private void carregar() {
        if (!Files.exists(arquivo)) return;
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            Object dados = in.readObject();
            if (dados instanceof ArrayList<?> lista) {
                for (Object item : lista) if (item instanceof Funcionario f) funcionarios.add(f);
                proximoId = funcionarios.stream().mapToInt(Funcionario::getId).max().orElse(0) + 1;
            }
        } catch (IOException | ClassNotFoundException | RuntimeException e) {
            System.err.println("Não foi possível carregar os funcionários: " + e.getMessage());
        }
    }
}
