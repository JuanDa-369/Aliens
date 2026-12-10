package com.krakedev.aliens;

public class Alien {
	
	private int tamaño;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	private double precioTotal = 0;
	
	public Alien(int tamaño, String color) {
		if(tamaño < 5) {
			this.tamaño = 5;
		}else if(tamaño > 30) {
			this.tamaño = 30;
		}else{
			this.tamaño = tamaño;
		}
		this.color = color;
		
		this.precioCuerpo = this.tamaño * 0.20;
		this.precioExtremidad = this.tamaño * 0.10;
		this.precioOjo = this.tamaño * 0.05;
	}
	
	public void imprimir() {
		String mensaje;
		
		mensaje = "Tamaño del Alien:" + tamaño + ", Color del Alien:" + color + 
		", Ojos:" + numeroOjos + ", Brazos:" + numeroBrazos + ", Pies:" + numeroPies
		+ ", Precio de la Extremidad:" + precioExtremidad + ", Precio del Ojo: " + precioOjo
		+ ", Precio del Cuerpo: " + precioCuerpo;
		System.out.println(mensaje);
	}
	
	public boolean agregarBrazos(int cantidadBrazos) {
		
		if(cantidadBrazos <= 0) {
			return false;
		}
		if(numeroBrazos + numeroPies + cantidadBrazos > 10) {
			return false;
		}
		this.numeroBrazos = this.numeroBrazos + cantidadBrazos;
		calcularPrecioTotal();
		    return true;
	}
	
   public boolean agregarPiernas(int cantidadPiernas) {
		
		if(cantidadPiernas <= 0) {
			return false;
		}
		if(numeroBrazos + numeroPies + cantidadPiernas > 10) {
			return false;
		}
		this.numeroPies = this.numeroPies + cantidadPiernas;
		calcularPrecioTotal();
		    return true;
	}
	
   public boolean agregarOjos(int cantidadOjos) {
	   if(cantidadOjos <= 0) {
		   return false;
	   }int maximoOjos = 0;
	   if(tamaño >= 5 && tamaño <= 10) {
		   maximoOjos = 3;
	   } if(tamaño > 10 && tamaño <= 20) {
		   maximoOjos = 5;
	   } if(tamaño > 20 && tamaño <= 30) {
		   maximoOjos = 7;
	   }if(numeroOjos + cantidadOjos > maximoOjos) {
		   return false;
	   }this.numeroOjos = this.numeroOjos + cantidadOjos;
	   calcularPrecioTotal();
	   return true;
   }
   
   public void calcularPrecioTotal() {
	   this.precioTotal= this.precioCuerpo
	   +((this.numeroBrazos + this.numeroPies) * this.precioExtremidad)
	   +(this.numeroOjos * this.precioOjo);
   }
	
   public double getPrecioTotal() {
	   return precioTotal;
   }
	
	public int getTamaño() {
		return tamaño;
	}
	
	
	public String getColor() {
		return color;
	}
	
	public int getNumeroOjos() {
		return numeroOjos;
	}
	
	public int getNumeroBrazos() {
		return numeroBrazos;
	}
	
	public int getNumeroPies() {
		return numeroPies;
	}
	
	public double getPrecioExtremidad() {
		return precioExtremidad;
	}
	
	public double getPrecioOjo() {
		return precioOjo;
	}
	
	public double getPrecioCuerpo() {
		return precioCuerpo;
	}
	
}
