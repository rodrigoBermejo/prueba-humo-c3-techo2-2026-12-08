package mx.colafeliz.clinica;

import java.util.ArrayList;
import java.util.List;

public class RegistroDeMascotas {
    private final List<Mascota> mascotas = new ArrayList<>();

    public void registrar(Mascota mascota) {
        mascotas.add(mascota);
    }

    public Mascota buscarPorNombre(String nombre) {
        for (Mascota mascota : mascotas) {
            if (mascota.getNombre().equals(nombre)) {
                return mascota;
            }
        }
        return null;
    }

    public List<Mascota> listar() {
        return List.copyOf(mascotas);
    }
}
