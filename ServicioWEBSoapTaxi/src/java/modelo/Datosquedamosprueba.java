/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

public class Datosquedamosprueba {
    
    public static List<Propietario> listaPropietarios = new ArrayList<>();

    public static void inicializarDatos() {
        // se evita duplicados
        if (!listaPropietarios.isEmpty()) {
            return;
        }


        Propietario p1 = new Propietario("0107909988", "Diego", "Granda", "0999999999", 60, 40);
        Taxi t1 = new Taxi(1, "AAA-1234", "Toyota", "Yaris", 2020);
        p1.getListaTaxis().add(t1);

        Chofer ch1 = new Chofer("0102233445", "Juan", "Perez", "0988888888", "Tipo E");
        t1.getListaChoferes().add(ch1);

        Jornada jDia1 = new Jornada(1, "DIA", "04/06/2026");
        Jornada jNoche1 = new Jornada(2, "NOCHE", "05/06/2026");
        ch1.getListaJornadas().add(jDia1);
        ch1.getListaJornadas().add(jNoche1);

      
        Carrera c1 = new Carrera(1, "Centro", "Terminal", 10, "08:00");
        Carrera c2 = new Carrera(2, "Terminal", "Mall", 10, "10:30");
        jDia1.getListaCarreras().add(c1);
        jDia1.getListaCarreras().add(c2);

        Carrera c3 = new Carrera(3, "Suburbio", "Centro", 0, "21:00");
        jNoche1.getListaCarreras().add(c3);

        listaPropietarios.add(p1);


        // Licencia Tip B
        Propietario p2 = new Propietario("1712345678", "Carlos", "Andrade", "0987654321", 50, 50);
        Taxi t2 = new Taxi(2, "PAA-5678", "Chevrolet", "Sail", 2022);
        p2.getListaTaxis().add(t2);

        // Chofer con Licencia Tipo B solicitado
        Chofer ch2 = new Chofer("", "Maria", "Belen", "0977777777", "Tipo B");
        t2.getListaChoferes().add(ch2);

        Jornada jDia2 = new Jornada(3, "DIA", "05/06/2026");
        ch2.getListaJornadas().add(jDia2);

        Carrera c4 = new Carrera(4, "La Carolina", "Aeropuerto", 25, "09:00");
        Carrera c5 = new Carrera(5, "Cumbayá", "CCI", 25, "14:20");
        jDia2.getListaCarreras().add(c4);
        jDia2.getListaCarreras().add(c5);

        listaPropietarios.add(p2);


        // Tipo C
        Propietario p3 = new Propietario("0923456781", "Jose", "Mendoza", "0966666666", 70, 30);
        Taxi t3 = new Taxi(3, "GAA-9012", "Hyundai", "Accent", 2021);
        p3.getListaTaxis().add(t3);

        // Chofer con Licencia Tipo C solicitado (Profesional para Taxis en Ecuador)
        Chofer ch3 = new Chofer("35", "Luis", "Castro", "0955555555", "Tipo C");
        t3.getListaChoferes().add(ch3);

        Jornada jNoche3 = new Jornada(4, "NOCHE", "05/06/2026");
        ch3.getListaJornadas().add(jNoche3);

        Carrera c6 = new Carrera(6, "Malecón 2000", "Urdesa", 10, "20:15");
        Carrera c7 = new Carrera(7, "Terminal", "Alborada", 20, "23:00");
        jNoche3.getListaCarreras().add(c6);
        jNoche3.getListaCarreras().add(c7);

        listaPropietarios.add(p3);
    }
}