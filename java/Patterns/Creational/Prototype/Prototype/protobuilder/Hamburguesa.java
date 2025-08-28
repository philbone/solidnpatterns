package protobuilder;

import java.util.List;
import java.util.ArrayList;

public class Hamburguesa {
    public enum Carne { VACUNO, POLLO } 
    public enum Size { MEDIO, GRANDE, EXTRA_GRANDE }    
    public enum Pan { NORMAL, CON_SEMILLAS }
    public enum Extra { CEBOLLA, QUESO, MAYONESA, PEPINILLO, HUEVO }

    private final Carne CARNE;
    private final Size SIZE;
    private final Pan PAN;
    private final List<Extra> EXTRAS;

    // Constructor privado: solo accesible desde el Builder
    private Hamburguesa(Builder builder) {
        this.CARNE = builder.carne;
        this.SIZE = builder.size;
        this.PAN = builder.pan;
        this.EXTRAS = builder.extras;
    }

    // Método copiar() (Prototype)
    public Hamburguesa copiar() {
        return new Hamburguesa(new Builder()
                .carne(this.CARNE)
                .size(this.SIZE)
                .pan(this.PAN)
                .extras(new ArrayList<>(this.EXTRAS)));
    }

    // Getters
    public Carne getCarne() { return CARNE; }
    public Size getSize() { return SIZE; }
    public Pan getPan() { return PAN; }
    public List<Extra> getExtras() { return EXTRAS; }

    @Override
    public String toString() {
        return "Hamburguesa{" +
                "carne=" + CARNE +
                ", size=" + SIZE +
                ", pan=" + PAN +
                ", extras=" + EXTRAS +
                '}';
    }

    // 🔑 Builder interno
    public static class Builder {
        private Carne carne;
        private Size size;
        private Pan pan;
        private List<Extra> extras = new ArrayList<>();

        public Builder carne(Carne carne) {
            this.carne = carne;
            return this;
        }

        public Builder size(Size size) {
            this.size = size;
            return this;
        }

        public Builder pan(Pan pan) {
            this.pan = pan;
            return this;
        }

        public Builder extra(Extra extra) {
            this.extras.add(extra);
            return this;
        }

        // Para inicializar con lista de extras ya existente
        public Builder extras(List<Extra> extras) {
            this.extras = extras;
            return this;
        }

        public Hamburguesa build() {
            return new Hamburguesa(this);
        }
    }
}
