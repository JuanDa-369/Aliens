package com.krakedev.aliens.testJUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestExtremidadesJUnit {
	
	@Test
	void testAgregarBrazos() {
		Alien a2 = new Alien(20,"gris");
		assertTrue(a2.agregarBrazos(3));
		assertEquals(3, a2.getNumeroBrazos());
		
		assertTrue(a2.agregarPiernas(4));
		assertEquals(4, a2.getNumeroPies());
		
		assertFalse(a2.agregarBrazos(0));
		assertFalse(a2.agregarPiernas(-2));
		assertEquals(3, a2.getNumeroBrazos());
		assertEquals(4, a2.getNumeroPies());	
	}
	
	@Test
	void testCasosLimites() {
		Alien a2 = new Alien(20,"gris");
		assertTrue(a2.agregarBrazos(10));
		assertEquals(10, a2.getNumeroBrazos());
		
		assertFalse(a2.agregarPiernas(1));
		assertEquals(0, a2.getNumeroPies());
		assertEquals(10, a2.getNumeroBrazos());
	}
	
	@Test
	void testCasoCombinado() {
		Alien a2 = new Alien(20,"gris");
		assertTrue(a2.agregarBrazos(4));
		assertTrue(a2.agregarPiernas(5));
		assertEquals(4, a2.getNumeroBrazos());
		assertEquals(5, a2.getNumeroPies());
		
		assertFalse(a2.agregarBrazos(2));
		assertEquals(4, a2.getNumeroBrazos());
		
		assertTrue(a2.agregarBrazos(1));
		assertEquals(5, a2.getNumeroBrazos());
		
	}
}
