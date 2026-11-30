package controller;

import model.Setor;
import java.util.ArrayList;
import java.util.List;

public class SetorController {
    private final ArrayList<Setor> setores = new ArrayList<>();
    public boolean cadastrarSetor(Setor setor) {
        if (setor == null || setor.getId() <= 0 || setor.getNome() == null || setor.getNome().isBlank()
                || buscarSetorPorId(setor.getId()) != null) return false;
        setores.add(setor); return true;
    }
    public List<Setor> listarSetores() { return new ArrayList<>(setores); }
    public Setor buscarSetorPorId(int id) { return setores.stream().filter(s -> s.getId() == id).findFirst().orElse(null); }
}
