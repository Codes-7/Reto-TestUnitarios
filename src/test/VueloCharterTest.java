package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import app.Piloto;
import app.VueloCharter;
import app.Viajero;

class VueloCharterTest {
	
	private Piloto piloto;
	private VueloCharter charter;
	private Viajero v1;
	private Viajero v2;
	
	@BeforeEach
	void setUp () {
		piloto = new Piloto("Amaia", "Santos", "789C", "P001", 1500);
		charter = new VueloCharter("CH900", piloto, 0, 100, 500);
		v1 = new Viajero("Ana", "Garcia", "111A", "Española");
		v2 = new Viajero ("Lucia", "Lopez", "222B", "Francesa");
	}

	@Test
	void testConstructorParametros() {
		assertEquals("CH900", charter.getCodigoVuelo());
		assertEquals(piloto, charter.getPiloto());
		assertEquals(0, charter.getNumeroPasajeros());
		assertEquals(100, charter.getPrecioPorPasajero());
		assertEquals(500, charter.getRecargoCharter());
	}
	
	@Test
	void testAgregarPasajero() {
		charter.setMaximoPasajeros(2);
		//agregar pasajeros
		assertTrue(charter.agregarPasajero(v1));
		assertTrue(charter.agregarPasajero(v2));
		//superar el máximo
		assertFalse(charter.agregarPasajero(new Viajero("Jon", "Perez", "333C", "Española")));
	}
	
	@Test
	void testObtenerPrecioVuelo() {
		charter.agregarPasajero(v1);
		charter.agregarPasajero(v2);
		assertEquals(700,charter.obtenerPrecioVuelo());
	}
	
	@Test
	void testToString() {
		String salida = charter.toString();
		assertTrue(salida.contains("CH900"));
		assertTrue(salida.contains("Recargo Charter"));
	}

}
