package com.miempresa.main;

// IMPORTAMOS LOS EJERCICIOS
import com.miempresa.ej1.*;
import com.miempresa.ej2.*;
import com.miempresa.ej3.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== EJERCICIO 1 =====");

        Pasaporte p = new Pasaporte("A123", LocalDate.now(), "foto.png", "png");
        Titular t = new Titular("Camila", "12345678");
        p.setTitular(t);

        System.out.println(p);


        System.out.println("\n===== EJERCICIO 2 =====");

        Bateria b = new Bateria("BAT800", 4000);
        Celular c = new Celular("IMEI0001", "Samsung", "A10", b);
        Usuario u = new Usuario("Camila", "12345678");
        c.setUsuario(u);

        System.out.println(c);


        System.out.println("\n===== EJERCICIO 3 =====");

        Autor a = new Autor("Borges", "Argentina");
        Editorial e = new Editorial("Sudamericana", "Buenos Aires");
        Libro l = new Libro("El Aleph", "ISBN1234", a, e);

        System.out.println(l);
    }
}
