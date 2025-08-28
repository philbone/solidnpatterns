package protodos;

public class Cafeteria {
    public static void main(String[] args) {
        // Prototipo base
        Hamburguesa clasica = new Hamburguesa(
                Hamburguesa.Carne.VACUNO,
                Hamburguesa.Size.GRANDE,
                Hamburguesa.Pan.CON_SEMILLAS,
                Hamburguesa.Extra.QUESO, Hamburguesa.Extra.CEBOLLA
        );

        // Clonamos con método copiar()
        Hamburguesa conHuevo = clasica.copiar();
        conHuevo.getExtras().add(Hamburguesa.Extra.HUEVO);

        // Otro prototipo
        Hamburguesa polloExtraGrande = new Hamburguesa(
                Hamburguesa.Carne.POLLO,
                Hamburguesa.Size.EXTRA_GRANDE,
                Hamburguesa.Pan.NORMAL,
                Hamburguesa.Extra.MAYONESA
        );

        // Copiamos y modificamos
        Hamburguesa polloConQueso = polloExtraGrande.copiar();
        polloConQueso.getExtras().add(Hamburguesa.Extra.QUESO);

        // Mostrar resultados
        System.out.println("Clásica: " + clasica);
        System.out.println("Con huevo: " + conHuevo);
        System.out.println("Pollo extra grande: " + polloExtraGrande);
        System.out.println("Pollo con queso: " + polloConQueso);
    }
}
