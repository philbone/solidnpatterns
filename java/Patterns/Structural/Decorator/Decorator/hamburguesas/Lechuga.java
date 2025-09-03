package hamburguesas;

public class Lechuga extends IngredienteExtra
{
    public Lechuga(Ingrediente _ingrediente) {
        super(_ingrediente);
    }

    @Override
    public String descripcion() {
        return ingrediente.descripcion() + " + Lechuga";
    }

    @Override
    public double precio() {
        return ingrediente.precio() + 0.75;
    }
}