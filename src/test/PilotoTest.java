package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import app.Piloto;

class PilotoTest {

	@Test
	void testConstructorVacio() {
		Piloto p = new Piloto();
		assertNotNull(p);
	}
	
	@Test
	void testConstructorParametros() {
		Piloto p = new Piloto("Amaia", "Santos", "789C", "P001", 1500);
		assertEquals("Amaia", p.getNombre());
		assertEquals("Santos", p.getApellido());
		assertEquals("789C", p.getDNI());
		assertEquals("P001", p.getCodigoPiloto());
		assertEquals(1500, p.getHorasDeVuelo());
		
	}
	
	@Test
	void testGetterSetter() {
		Piloto p = new Piloto();
		p.setCodigoPiloto("P777");
		p.setHorasDeVuelo(2000);
		
		assertEquals("P777", p.getCodigoPiloto());
		assertEquals(2000, p.getHorasDeVuelo());
	}
	
	@Test
	void testToString() {
		Piloto p = new Piloto("Ana", "Salcedo", "444T", "P002", 3500);
		String solucion = p.toString();
		assertTrue(solucion.contains("Ana"));
		assertTrue(solucion.contains("P002"));
		assertTrue(solucion.contains(" | Horas="));
	}

}
