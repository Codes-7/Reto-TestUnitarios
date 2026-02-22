package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import app.Viajero;

class ViajeroTest {

	@Test
	void testConstructorVacio() {
		Viajero v = new Viajero();
		assertNotNull(v);
		
	}
	
	@Test
	void testConstructorParametros() {
		Viajero v = new Viajero("Lucia", "Nuñez", "222A", "Española");
		assertEquals("Lucia", v.getNombre());
		assertEquals("Nuñez", v.getApellido());
		assertEquals("222A", v.getDNI());
		assertEquals("Española", v.getNacionalidad());
	}
	
	@Test
	void testGetSetNacionalidad() {
		Viajero v = new Viajero();
		v.setNacionalidad("Inglesa");
		assertEquals("Inglesa", v.getNacionalidad());
	}
	
	@Test
	void testToString() {
		Viajero v = new Viajero("Marta", "López", "999X", "Española");
		String solucion = v.toString();
		assertTrue(solucion.contains("Marta"));
		assertTrue(solucion.contains("Española"));
		
	}

}
