package protobuilder;

public class Cafeteria {
    public static void main(String[] args) {
        // Prototipo base usando Builder
        Hamburguesa clasica = new Hamburguesa.Builder()
                .carne(Hamburguesa.Carne.VACUNO)
                .size(Hamburguesa.Size.GRANDE)
                .pan(Hamburguesa.Pan.CON_SEMILLAS)
                .extra(Hamburguesa.Extra.QUESO)
                .extra(Hamburguesa.Extra.CEBOLLA)
                .build();

        // Copia con Prototype y variación
        Hamburguesa conHuevo = clasica.copiar();
        conHuevo.getExtras().add(Hamburguesa.Extra.HUEVO);

        // Otro prototipo con Builder
        Hamburguesa polloExtraGrande = new Hamburguesa.Builder()
                .carne(Hamburguesa.Carne.POLLO)
                .size(Hamburguesa.Size.EXTRA_GRANDE)
                .pan(Hamburguesa.Pan.NORMAL)
                .extra(Hamburguesa.Extra.MAYONESA)
                .build();

        // Copia y variación
        Hamburguesa polloConQueso = polloExtraGrande.copiar();
        polloConQueso.getExtras().add(Hamburguesa.Extra.QUESO);

        // Mostrar resultados
        System.out.println("Clásica: " + clasica);
        System.out.println("Con huevo: " + conHuevo);
        System.out.println("Pollo extra grande: " + polloExtraGrande);
        System.out.println("Pollo con queso: " + polloConQueso);
    }
}
