package com.krakedev.herencia;

public class Padre {
	private int defectos;
	private int virtud;
	
	
	@Override
	public String toString() {
		return "Defectos:"+ defectos+"Virtudes: "+ virtud;
	}
	
	
	public Padre(int virtud, int defectos) {
		this.defectos= defectos;
		this.virtud=virtud;
	}
	
	public Padre() {
		System.out.println("Soy el constructor vacio padre");
		
	}
	
	public int getDefectos() {
		return defectos;
	}
	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}
	public int getVirtud() {
		return virtud;
	}
	public void setVirtud(int virtud) {
		this.virtud = virtud;
	}
	public void imprimir() {
		System.out.println("Virtudes"+virtud);
		System.out.println("Defectos"+defectos);

	}


public void guardarScreto() {
	 System.out.println("Esto no se hereda");
}

}