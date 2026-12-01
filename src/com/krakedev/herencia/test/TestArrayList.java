
package com.krakedev.herencia.test;

import java.util.ArrayList;

import com.krakedev.herencia.Hija;

public class TestArrayList {

    public static void main(String[] args) {

        ArrayList<Hija> listaDeHijas = new ArrayList<Hija>();

        Hija hija1 = new Hija();
        hija1.setDefectos(2);
        hija1.setVirtud(4);
        hija1.setNombre("Ana");

        listaDeHijas.add(hija1);


        Hija hija2 = new Hija();
        hija2.setDefectos(6);
        hija2.setVirtud(3);
        hija2.setNombre("Maria");

        listaDeHijas.add(hija2);


        Hija hija3 = new Hija();
        hija3.setDefectos(5);
        hija3.setVirtud(5);
        hija3.setNombre("Sofia");

        listaDeHijas.add(hija3);


        System.out.println(listaDeHijas);

    }

}
