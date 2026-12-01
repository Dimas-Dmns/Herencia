
package com.krakedev.herencia.test;

import com.krakedev.herencia.Padre;
import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;

public class TestAhorros {

    public static void main(String[] args) {

        double monto = 100;


        Padre padre = new Padre(
                8,
                2,
                "Carlos"
        );

        padre.ahorrar(monto);

        System.out.println("===== PADRE =====");
        System.out.println(padre);



        Hija hija = new Hija(
                7,
                3,
                "Maria"
        );

        hija.ahorrar(monto);

        System.out.println("\n===== HIJA =====");
        System.out.println(hija);



        Hijo hijo = new Hijo(
                9,
                2,
                5,
                "Daniel"
        );

        hijo.ahorrar(monto);

        System.out.println("\n===== HIJO =====");
        System.out.println(hijo);

    }

}
