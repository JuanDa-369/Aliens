package com.krakedev.aliens.testJUnit;
import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;
import com.krakedev.aliens.Alien;

public class TestValidarJUnit {

	@Test
	void testAsignaciónAtributos() {
	
		Alien a2 = new Alien(20,"gris");
		
		assertEquals(20, a2.getTamaño());
		assertEquals("gris", a2.getColor());
		assertEquals(0, a2.getNumeroOjos());
		assertEquals(0, a2.getNumeroBrazos());
		assertEquals(0, a2.getNumeroPies());
	}
	
	@Test
	void testRestricciónesTamaño() {
		
		Alien a1 = new Alien(3,"azul");
		assertEquals(5, a1.getTamaño());
		
		Alien a2 = new Alien(20,"gris");
		assertEquals(20, a2.getTamaño());
		
		Alien a3 = new Alien(35, "verde");
		assertEquals(30, a3.getTamaño());

	}
	
	@Test
	void tetsCalculoPrecio() {
		
		Alien a1 = new Alien(3,"azul");
		assertEquals(1.0, a1.getPrecioCuerpo(), 0.0001);
		assertEquals(0.5,a1.getPrecioExtremidad(), 0.0001);
		assertEquals(0.25, a1.getPrecioOjo(), 0.0001);
		
		
		Alien a2 = new Alien(20,"azul");
		assertEquals(4.0, a2.getPrecioCuerpo(), 0.0001);
		assertEquals(2.0, a2.getPrecioExtremidad(), 0.0001);
		assertEquals(1.0, a2.getPrecioOjo(), 0.0001);
	}
	
	
}

