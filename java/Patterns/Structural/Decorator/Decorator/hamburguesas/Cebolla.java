package hamburguesas;

public class Cebolla extends IngredienteExtra
{
    public Cebolla(Ingrediente _ingrediente) {
        super(_ingrediente);
    }

    @Override
    public String descripcion() {
        return ingrediente.descripcion() + " + Cebolla";
    }

    @Override
    public double precio() {
        return ingrediente.precio() + 0.50;
    }
}
