
package model;

public class Tarifa {
    private final Temporada temporada;
    private final double precioPorPersonaPorNoche;

    public Tarifa(Temporada var1, double var2) {
        if (var1 == null) {
            throw new IllegalArgumentException("La temporada es obligatoria.");
        } else if (var2 < (double)0.0F) {
            throw new IllegalArgumentException("La tarifa no puede ser negativa.");
        } else {
            this.temporada = var1;
            this.precioPorPersonaPorNoche = var2;
        }
    }

    public Temporada getTemporada() {
        return this.temporada;
    }

    public double getPrecioPorPersonaPorNoche() {
        return this.precioPorPersonaPorNoche;
    }

    public double valorNoche(int var1) {
        return (double)var1 * this.precioPorPersonaPorNoche;
    }

    public String toString() {
        String var10000 = this.temporada.getDescripcion();
        return var10000 + ": $" + this.precioPorPersonaPorNoche + " por persona y noche";
    }
}
