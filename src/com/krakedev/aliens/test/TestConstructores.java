package com.krakedev.aliens.test;

import com.krakedev.aliens.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		
		Alien a1 = new Alien(3,"azul");
		System.out.println("----Alien 1----");
		a1.imprimir();
		
		Alien a2 = new Alien(20,"gris");
		System.out.println("----Alien 2----");
		a2.imprimir();
		
		Alien a3 = new Alien(35, "verde");
		System.out.println("----Alien 3----");
		a3.imprimir();
	}

}