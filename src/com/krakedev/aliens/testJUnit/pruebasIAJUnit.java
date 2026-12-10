package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class pruebasIAJUnit {

	private static final double DELTA = 0.0001;

	@Test
	void validarAtributosIniciales() {
		Alien alien = new Alien(18, "morado");

		assertEquals(18, alien.getTamaño());
		assertEquals("morado", alien.getColor());
		assertEquals(0, alien.getNumeroOjos());
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	@Test
	void validarRestriccionesTamano() {
		Alien menor = new Alien(2, "amarillo");
		assertEquals(5, menor.getTamaño());

		Alien mayor = new Alien(40, "naranja");
		assertEquals(30, mayor.getTamaño());

		Alien minBorde = new Alien(5, "rojo");
		assertEquals(5, minBorde.getTamaño());

		Alien maxBorde = new Alien(30, "azul");
		assertEquals(30, maxBorde.getTamaño());
	}

	@Test
	void validarCalculoPrecios() {
		Alien alienValido = new Alien(20, "gris");
		assertEquals(4.0, alienValido.getPrecioCuerpo(), DELTA);
		assertEquals(2.0, alienValido.getPrecioExtremidad(), DELTA);
		assertEquals(1.0, alienValido.getPrecioOjo(), DELTA);

		Alien alienAjustadoMin = new Alien(1, "blanco");
		assertEquals(1.0, alienAjustadoMin.getPrecioCuerpo(), DELTA);
		assertEquals(0.5, alienAjustadoMin.getPrecioExtremidad(), DELTA);
		assertEquals(0.25, alienAjustadoMin.getPrecioOjo(), DELTA);

		Alien alienAjustadoMax = new Alien(50, "verde");
		assertEquals(6.0, alienAjustadoMax.getPrecioCuerpo(), DELTA);
		assertEquals(3.0, alienAjustadoMax.getPrecioExtremidad(), DELTA);
		assertEquals(1.5, alienAjustadoMax.getPrecioOjo(), DELTA);
	}
}