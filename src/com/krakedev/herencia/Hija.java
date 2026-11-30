package com.krakedev.herencia;

public class Hija extends Padre {

	public void escucharBadBunny() {
		System.out.println("Escuchando esta musica");
	}

	@Override
	public String toString() {
		return "Hija [toString()=" + super.toString() + ", getDefectos()=" + getDefectos() + ", getVirtud()="
				+ getVirtud() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	
	public Hija(int virtud, int defectos) {
		super(virtud,defectos);
		
	}
}
