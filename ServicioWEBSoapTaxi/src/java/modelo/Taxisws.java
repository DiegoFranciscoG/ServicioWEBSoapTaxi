/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Taxisws {

    // 1. Obtener Ganancia Total del Propietario
    public static double obtenerGananciaPropietario(String cedula) {
        // Llamamos a la clase de datos para asegurar que estén cargados
        Datosquedamosprueba.inicializarDatos();
        
        
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            if (p.getCedula().equals(cedula)) {
                double recaudadoTotal = 0;
                
                for (Taxi t : p.getListaTaxis()) {
                    for (Chofer ch : t.getListaChoferes()) {
                        for (Jornada j : ch.getListaJornadas()) {
                            for (Carrera c : j.getListaCarreras()) {
                                recaudadoTotal += c.getValorCarrera();
                            }
                        }
                    }
                }
                return recaudadoTotal * (p.getPorcentajePropietario() / 100);
            }
        }
        return 0;
    }

    // 2. Consultar Ganancia del Chofer
    public static double obtenerGananciaChofer(String cedulaChofer) {
        Datosquedamosprueba.inicializarDatos();
        
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            for (Taxi t : p.getListaTaxis()) {
                for (Chofer ch : t.getListaChoferes()) {
                    if (ch.getCedula().equals(cedulaChofer)) {
                        double recaudadoChofer = 0;
                        
                        for (Jornada j : ch.getListaJornadas()) {
                            for (Carrera c : j.getListaCarreras()) {
                                recaudadoChofer += c.getValorCarrera();
                            }
                        }
                        return recaudadoChofer * (p.getPorcentajeChofer() / 100.0);
                    }
                }
            }
        }
        return 0;
    }

    // 3. Obtener Cantidad Total de Carreras por placa
    public static int obtenerTotalCarrerasPorTaxi(String placa) {
        Datosquedamosprueba.inicializarDatos();
        int totalCarreras = 0;
        
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            for (Taxi t : p.getListaTaxis()) {
                if (t.getPlaca().equalsIgnoreCase(placa)) {
                    for (Chofer ch : t.getListaChoferes()) {
                        for (Jornada j : ch.getListaJornadas()) {
                            totalCarreras += j.getListaCarreras().size();
                        }
                    }
                    return totalCarreras;
                }
            }
        }
        return 0;
    }

    // 4. Consultar cuál de los Taxis deja más dinero bruto
    public static String obtenerTaxiMasRentable(String cedulaPropietario) {
        Datosquedamosprueba.inicializarDatos();
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            if (p.getCedula().equals(cedulaPropietario)) {
                Taxi taxiMasRentable = null;
                double maxIngreso = -1;

                for (Taxi t : p.getListaTaxis()) {
                    double ingresoTaxi = 0;
                    for (Chofer ch : t.getListaChoferes()) {
                        for (Jornada j : ch.getListaJornadas()) {
                            for (Carrera c : j.getListaCarreras()) {
                                ingresoTaxi += c.getValorCarrera();
                            }
                        }
                    }
                    if (ingresoTaxi > maxIngreso) {
                        maxIngreso = ingresoTaxi;
                        taxiMasRentable = t;
                    }
                }
                if (taxiMasRentable != null) {
                    return "Placa: " + taxiMasRentable.getPlaca() + " (Ingreso: $" + maxIngreso + ")";
                }
            }
        }
        return "No encontrado";
    }

    // 5. Consultar Chofer con mayor número de carreras
    public static String obtenerMejorChofer(String cedulaPropietario) {
        Datosquedamosprueba.inicializarDatos();
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            if (p.getCedula().equals(cedulaPropietario)) {
                Chofer mejorChofer = null;
                int maxCarreras = -1;

                for (Taxi t : p.getListaTaxis()) {
                    for (Chofer ch : t.getListaChoferes()) {
                        int carrerasChofer = 0;
                        for (Jornada j : ch.getListaJornadas()) {
                            carrerasChofer += j.getListaCarreras().size();
                        }
                        if (carrerasChofer > maxCarreras) {
                            maxCarreras = carrerasChofer;
                            mejorChofer = ch;
                        }
                    }
                }
                if (mejorChofer != null) {
                    return mejorChofer.getNombres() + " " + mejorChofer.getApellidos() + " (" + maxCarreras + " carreras)";
                }
            }
        }
        return "No encontrado";
    }

    // 6. Consulta por Jornada
    public static double obtenerIngresosPorJornada(String placa, String jornada) {
        Datosquedamosprueba.inicializarDatos();
        double totalJornada = 0;
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            for (Taxi t : p.getListaTaxis()) {
                if (t.getPlaca().equalsIgnoreCase(placa)) {
                    for (Chofer ch : t.getListaChoferes()) {
                        for (Jornada j : ch.getListaJornadas()) {
                            if (j.getTipo().equalsIgnoreCase(jornada)) {
                                for (Carrera c : j.getListaCarreras()) {
                                    totalJornada += c.getValorCarrera();
                                }
                            }
                        }
                    }
                }
            }
        }
        return totalJornada;
    }

    // 7. Consultar Total Bruto Recaudado por un Taxi en particular
    public static double obtenerTotalRecaudadoTaxi(String placa) {
        Datosquedamosprueba.inicializarDatos();
        double totalTaxi = 0;
        for (Propietario p : Datosquedamosprueba.listaPropietarios) {
            for (Taxi t : p.getListaTaxis()) {
                if (t.getPlaca().equalsIgnoreCase(placa)) {
                    for (Chofer ch : t.getListaChoferes()) {
                        for (Jornada j : ch.getListaJornadas()) {
                            for (Carrera c : j.getListaCarreras()) {
                                totalTaxi += c.getValorCarrera();
                            }
                        }
                    }
                    return totalTaxi;
                }
            }
        }
        return 0;
    }
}