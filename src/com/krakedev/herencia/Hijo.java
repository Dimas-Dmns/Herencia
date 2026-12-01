package com.krakedev.herencia;

public class Hijo extends Padre {

    private int juguetes;

    public Hijo(String virtud, String defectos, int juguetes) {
        super(virtud, defectos);
        this.juguetes = juguetes;
    }

    public int getJuguetes() {
        return juguetes;
    }

    public void setJuguetes(int juguetes) {
        this.juguetes = juguetes;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", juguetes: " + juguetes;
    }
}