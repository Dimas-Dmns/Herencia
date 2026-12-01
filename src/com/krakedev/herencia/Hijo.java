
package com.krakedev.herencia;

public class Hijo extends Padre {

    private int juguetes;

    public Hijo(int virtud, int defectos, int juguetes) {
        super(virtud, defectos);
        this.juguetes = juguetes;
    }

    public Hijo(int virtud, int defectos, int juguetes, String nombre) {
        super(virtud, defectos, nombre);
        this.juguetes = juguetes;
    }

    public int getJuguetes() {
        return juguetes;
    }

    public void setJuguetes(int juguetes) {
        this.juguetes = juguetes;
    }

    @Override
    public void ahorrar(double monto) {
        super.ahorrar(monto * 0.50);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Juguetes: " + juguetes;
    }

}
