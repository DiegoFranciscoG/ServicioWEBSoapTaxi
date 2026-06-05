/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package sw;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import modelo.Taxisws;

@WebService(serviceName = "ConversionSw")
public class ConversionSw {

    @WebMethod(operationName = "obtenerGananciaPropietario")
    public double obtenerGananciaPropietario(@WebParam(name = "cedula") String cedula) {
        return Taxisws.obtenerGananciaPropietario(cedula);
    }

    @WebMethod(operationName = "obtenerGananciaChofer")
    public double obtenerGananciaChofer(@WebParam(name = "cedulaChofer") String cedulaChofer) {
        return Taxisws.obtenerGananciaChofer(cedulaChofer);
    }

    @WebMethod(operationName = "obtenerTotalCarrerasPorTaxi")
    public int obtenerTotalCarrerasPorTaxi(@WebParam(name = "placa") String placa) {
        return Taxisws.obtenerTotalCarrerasPorTaxi(placa);
    }

    @WebMethod(operationName = "obtenerTaxiMasRentable")
    public String obtenerTaxiMasRentable(@WebParam(name = "cedulaPropietario") String cedulaPropietario) {
        return Taxisws.obtenerTaxiMasRentable(cedulaPropietario);
    }

    @WebMethod(operationName = "obtenerMejorChofer")
    public String obtenerMejorChofer(@WebParam(name = "cedulaPropietario") String cedulaPropietario) {
        return Taxisws.obtenerMejorChofer(cedulaPropietario);
    }

    @WebMethod(operationName = "obtenerIngresosPorJornada")
    public double obtenerIngresosPorJornada(@WebParam(name = "placa") String placa, @WebParam(name = "jornada") String jornada) {
        return Taxisws.obtenerIngresosPorJornada(placa, jornada);
    }

    @WebMethod(operationName = "obtenerTotalRecaudadoTaxi")
    public double obtenerTotalRecaudadoTaxi(@WebParam(name = "placa") String placa) {
        return Taxisws.obtenerTotalRecaudadoTaxi(placa);
    }
}