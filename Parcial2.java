package pkg1codigo.parcial.pkg2;

import java.time.LocalDate;

class Persona {
    private String nombre;
    private String nif;
    private LocalDate fechaNac;

    public Persona(String nombre, String nif, LocalDate fechaNac) {
        this.nombre = nombre;
        this.nif = nif;
        this.fechaNac = fechaNac;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNif() { return nif; }
    public void setNif(String nif) { this.nif = nif; }

    public LocalDate getFechaNac() { return fechaNac; }
    public void setFechaNac(LocalDate fechaNac) { this.fechaNac = fechaNac; }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", nif='" + nif + '\'' +
                ", fechaNac=" + fechaNac +
                '}';
    }
}

class Jugador extends Persona {
    private int numFed;

    public Jugador(String nombre, String nif, LocalDate fechaNac, int numFed) {
        super(nombre, nif, fechaNac);
        this.numFed = numFed;
    }

    public int getNumFed() { return numFed; }
    public void setNumFed(int numFed) { this.numFed = numFed; }

    @Override
    public String toString() {
        return "Jugador{" +
                "numFed=" + numFed +
                ", nombre='" + getNombre() + '\'' +
                ", nif='" + getNif() + '\'' +
                ", fechaNac=" + getFechaNac() +
                '}';
    }
}

public class Parcial2 {
    public static void main(String[] args) {
        Jugador j = new Jugador("Carlos Pérez", "12345678A", LocalDate.of(2000, 5, 20), 4567);
        System.out.println(j);
    }
}
