package mx.colafeliz.clinica;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public Map<String, Double> resumenPorEspecie() {
        Map<String, Double> pesoTotal = new LinkedHashMap<>();
        for (Mascota mascota : mascotas) {
            pesoTotal.merge(mascota.getEspecie(), mascota.getPesoKg(), Double::sum);
        }
        return pesoTotal;
    }

    public void registrarPeso(String nombre, double pesoNuevo) {
        buscarPorNombre(nombre).cambiarPeso(pesoNuevo);
    }
}
