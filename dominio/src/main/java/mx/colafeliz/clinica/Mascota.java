package mx.colafeliz.clinica;

public class Mascota {
    private final String nombre;
    private final String especie;
    private double peso;

    public Mascota(String nombre, String especie, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public double getPesoKg() {
        return peso;
    }

    public void cambiarPesoKg(double pesoNuevo) {
        if (pesoNuevo <= 0) {
            throw new IllegalArgumentException("El peso tiene que ser mayor que cero");
        }
        this.peso = pesoNuevo;
    }
}
