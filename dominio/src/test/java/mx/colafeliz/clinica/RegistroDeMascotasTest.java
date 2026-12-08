package mx.colafeliz.clinica;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegistroDeMascotasTest {

    @Test
    void buscarPorNombreEncuentraAPaco() {
        RegistroDeMascotas registro = new RegistroDeMascotas();
        registro.registrar(new Mascota("Paco", "AVE", 0.3));
        assertEquals("AVE", registro.buscarPorNombre("Paco").getEspecie());
    }

    @Test
    void resumenPorEspecieSumaElPesoDeCadaEspecie() {
        RegistroDeMascotas registro = new RegistroDeMascotas();
        registro.registrar(new Mascota("Canela", "PERRO", 12.0));
        registro.registrar(new Mascota("Firulais", "PERRO", 20.0));
        registro.registrar(new Mascota("Paco", "AVE", 0.3));
        assertEquals(32.0, registro.resumenPorEspecie().get("PERRO"), 0.001);
    }

    @Test
    void registrarPesoCambiaElPesoDeCanela() {
        RegistroDeMascotas registro = new RegistroDeMascotas();
        registro.registrar(new Mascota("Canela", "PERRO", 12.0));
        registro.registrarPeso("Canela", 12.5);
        assertEquals(12.5, registro.buscarPorNombre("Canela").getPesoKg(), 0.001);
    }
}
