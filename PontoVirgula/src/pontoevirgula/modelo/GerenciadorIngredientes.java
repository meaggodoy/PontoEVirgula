package pontoevirgula.modelo;

import java.util.ArrayList;

public class GerenciadorIngredientes {
    private final ArrayList<Ingrediente> ingredientes = new ArrayList<>();

    public boolean adicionarIngrediente(Ingrediente ingrediente) {
        if (ingrediente == null || buscarPorId(ingrediente.getIdIngrediente()) != null) return false;
        ingredientes.add(ingrediente);
        return true;
    }

    public Ingrediente buscarPorId(int id) {
        for (Ingrediente ingrediente : ingredientes) {
            if (ingrediente.getIdIngrediente() == id) return ingrediente;
        }
        return null;
    }

    public ArrayList<Ingrediente> listarTodos() {
        return new ArrayList<>(ingredientes);
    }
}
