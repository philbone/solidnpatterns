package hamburguesas;

public class Tocino extends IngredienteExtra
{
    public Tocino(Ingrediente _ingrediente) {
        super(_ingrediente);
    }

    @Override
    public String descripcion() {
        return ingrediente.descripcion() + " + Tocino";
    }

    @Override
    public double precio() {
        return ingrediente.precio() + 2.00;
    }
}