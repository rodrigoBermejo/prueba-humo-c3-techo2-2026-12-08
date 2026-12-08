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
}
