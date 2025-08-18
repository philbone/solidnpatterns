package correctway;

public class CalculadoraArea
{
    // Cumple OCP: No hay que modificarla al añadir nuevas figuras
    public double calcularArea(Figura figura) {
        return figura.calcularArea();
    }
}