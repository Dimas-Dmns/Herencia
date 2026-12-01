
package com.krakedev.herencia;

public class Padre {

    private int defectos;
    private int virtud;
    private double totalAhorrado;
    private String nombre;

    public Padre() {
        System.out.println("Soy el constructor vacio padre");
        this.totalAhorrado = 0;
        this.nombre = "Sin nombre";
    }

    public Padre(int virtud, int defectos) {
        this.virtud = virtud;
        this.defectos = defectos;
        this.totalAhorrado = 0;
        this.nombre = "Sin nombre";
    }

    public Padre(int virtud, int defectos, String nombre) {
        this.virtud = virtud;
        this.defectos = defectos;
        this.nombre = nombre;
        this.totalAhorrado = 0;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTotalAhorrado() {
        return totalAhorrado;
    }

    public void setTotalAhorrado(double totalAhorrado) {
        this.totalAhorrado = totalAhorrado;
    }

    public void ahorrar(double monto) {
        totalAhorrado += monto;
    }

    public void imprimir() {
        System.out.println("Virtudes: " + virtud);
        System.out.println("Defectos: " + defectos);
    }

    public void guardarScreto() {
        System.out.println("Esto no se hereda");
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre
                + ", Defectos: " + defectos
                + ", Virtudes: " + virtud
                + ", Total ahorrado: " + totalAhorrado;
    }
}
