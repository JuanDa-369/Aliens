package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestPrecioTotalJUnit {

	@Test
	void testCalculoPrecioTotal() {
		Alien alien = new Alien(20, "azul");

		assertEquals(0.0, alien.getPrecioTotal(), 0.0001);
		assertTrue(alien.agregarBrazos(2));
		assertEquals(8.0, alien.getPrecioTotal(), 0.0001);
		assertTrue(alien.agregarPiernas(1));
		assertEquals(10.0, alien.getPrecioTotal(), 0.0001);

		
		assertTrue(alien.agregarOjos(2));
		assertEquals(12.0, alien.getPrecioTotal(), 0.0001);
	}

	@Test
	void testNoAlteraPrecioSiFalla() {
		Alien alien = new Alien(20, "gris");

	
		assertTrue(alien.agregarBrazos(4));
		assertTrue(alien.agregarOjos(2));
		double precioAntes = alien.getPrecioTotal();

		assertFalse(alien.agregarBrazos(0));
		assertFalse(alien.agregarPiernas(-1));
		assertFalse(alien.agregarOjos(0));

		assertFalse(alien.agregarOjos(4));

		assertFalse(alien.agregarPiernas(7));

		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
		assertEquals(2, alien.getNumeroOjos());
		assertEquals(precioAntes, alien.getPrecioTotal(), 0.0001);
	}

	@Test
	void testRestriccionesOjosPorTamaño() {
		
		Alien alienPequeno = new Alien(10, "verde");
		assertTrue(alienPequeno.agregarOjos(3));
		assertFalse(alienPequeno.agregarOjos(1));
		assertEquals(3, alienPequeno.getNumeroOjos());

	
		Alien alienMediano = new Alien(20, "verde");
		assertTrue(alienMediano.agregarOjos(5));
		assertFalse(alienMediano.agregarOjos(1));
		assertEquals(5, alienMediano.getNumeroOjos());

	
		Alien alienGrande = new Alien(25, "verde");
		assertTrue(alienGrande.agregarOjos(7));
		assertFalse(alienGrande.agregarOjos(1));
		assertEquals(7, alienGrande.getNumeroOjos());
	}
}