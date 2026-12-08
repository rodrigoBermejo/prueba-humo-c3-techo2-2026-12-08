package mx.colafeliz.clinica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MascotaTest {

    @Test
    void cambiarPesoGuardaElPesoNuevo() {
        Mascota canela = new Mascota("Canela", "PERRO", 12.0);
        canela.cambiarPesoKg(12.5);
        assertEquals(12.5, canela.getPesoKg(), 0.001);
    }

    @Test
    void unPesoDeCeroNoSeAcepta() {
        Mascota firulais = new Mascota("Firulais", "PERRO", 20.0);
        assertThrows(IllegalArgumentException.class, () -> firulais.cambiarPesoKg(0));
    }
}
