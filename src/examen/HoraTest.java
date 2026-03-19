package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HoraTest {

	@Test
	void CP1() {
		boolean esperado = (Hora.validarHora(0, 0, 0));
		boolean respuesta = true;
		assertEquals(esperado, respuesta);
	}
	@Test
	void CP2() {
		boolean esperado = (Hora.validarHora(0, 0, -1));
		boolean respuesta = false;
		assertEquals(esperado, respuesta);
	}
	@Test
	void CP3() {
		boolean esperado = (Hora.validarHora(0, -1, 0));
		boolean respuesta = false;
		assertEquals(esperado, respuesta);
	}
	@Test
	void CP4() {
		boolean esperado = (Hora.validarHora(0, 65, 0));
		boolean respuesta = false;
		assertEquals(esperado, respuesta);
	}

}
