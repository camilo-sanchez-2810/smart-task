package smarttask;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import sence.smarttask.models.enums.NivelPrioridad;


public class NivelPrioridadTest {

	@Test
	@DisplayName("fromInt() debe retornar el nivel correcto para valores válidos")
	void testFromInt() {
		assertEquals(NivelPrioridad.NORMAL, NivelPrioridad.fromInt(1));
		assertEquals(NivelPrioridad.URGENTE, NivelPrioridad.fromInt(2));
	}

	@Test
	@DisplayName("fromInt() debe lanzar excepción para valores inválidos")
	void testFromIntInvalido() {
		assertThrows(IllegalArgumentException.class, () -> {
			NivelPrioridad.fromInt(3);
		});
	}
	
	@Test
	@DisplayName("obtenerDescripcion() debe retornar la descripción correcta")
	void testObtenerDescripcion() {
		assertEquals("Normal", NivelPrioridad.NORMAL.obtenerDescripcion());
		assertEquals("Urgente", NivelPrioridad.URGENTE.obtenerDescripcion());
	}
	
	
}
