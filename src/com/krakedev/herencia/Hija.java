
package com.krakedev.herencia;

public class Hija extends Padre {

    public Hija() {
        super();
    }

    public Hija(int virtud, int defectos) {
        super(virtud, defectos);
    }

    public Hija(int virtud, int defectos, String nombre) {
        super(virtud, defectos, nombre);
    }

    public void escucharBadBunny() {
        System.out.println("Escuchando Bad Bunny");
    }

}
