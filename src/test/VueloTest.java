package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.Vuelo;
import app.Piloto;
import app.Viajero;

class VueloTest {
	private Vuelo vuelo;
	private Piloto piloto;
	private Viajero v1;
	private Viajero v2;
	
	
	@BeforeEach
	void setUp() {
		piloto = new Piloto("Amaia", "Santos", "789C", "P001", 1500);
		vuelo = new Vuelo ("IB300", piloto, 0, 120);
		v1 = new Viajero("Ana", "Garcia", "111A", "Española");
		v2 = new Viajero ("Lucia", "Lopez", "222B", "Francesa");
	}

	@Test
	void testConstructorVacio() {
		Vuelo v = new Vuelo();
		assertNotNull(v);
	}
	
	@Test
	void testConstructorParametros() {
		assertEquals("IB300", vuelo.getCodigoVuelo());
		assertEquals(piloto, vuelo.getPiloto());
		assertEquals(0, vuelo.getNumeroPasajeros());
		assertEquals(120, vuelo.getPrecioPorPasajero());
		assertNotNull(vuelo.getListaPasajeros());
		assertEquals(0, vuelo.getListaPasajeros().size());
	}
	
	@Test
	void testGettersSetters() {
		Vuelo v = new Vuelo ();
		v.setCodigoVuelo("IB100");
		v.setPiloto(piloto);
		v.setNumeroPasajeros(1);
		v.setPrecioPorPasajero(100);
		
		assertEquals("IB100", v.getCodigoVuelo());
		assertEquals(piloto, v.getPiloto());
		assertEquals(1, v.getNumeroPasajeros());
		assertEquals(100, v.getPrecioPorPasajero());
		
	}
	
	@Test
	void testGetListaPasajeros() {
		//Primero comprobamos que la lista está vacía
		assertNotNull(vuelo.getListaPasajeros());
		assertEquals (0, vuelo.getListaPasajeros().size());
		
		//Añadimos un pasajero
		vuelo.agregarPasajero(v1);
		
		//Comprobamps que se añade a la lista
		assertEquals(1, vuelo.getListaPasajeros().size());
		assertEquals(v1, vuelo.getListaPasajeros().get(0));
		
		//Añadimos un segundo pasajero y comprobamos que se actualiza
		vuelo.agregarPasajero(v2);
		assertEquals(2, vuelo.getListaPasajeros().size());
		assertEquals(v2, vuelo.getListaPasajeros().get(1));
		
	}
	
	@Test
	void testObtenerPrecioVuelo() {
		assertEquals(0, vuelo.obtenerPrecioVuelo());
	}
	
	@Test
	void testToString() {
		String solucion = vuelo.toString();
		assertTrue(solucion.contains(" | Precio/P: "));
		assertTrue(solucion.contains("IB300"));
		assertTrue(solucion.contains("0"));
	}

}
