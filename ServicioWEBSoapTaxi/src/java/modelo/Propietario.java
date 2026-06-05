/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

public class Propietario {
    private String cedula; 
    private String nombres;
    private String apellidos;
    private String telefono;
    private double porcentajePropietario;
    private double porcentajeChofer;

    private java.util.List<Taxi> listaTaxis = new java.util.ArrayList<>();
    
    public Propietario(String cedula, String nombres, String apellidos, String telefono, double porcentajePropietario, double porcentajeChofer) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.porcentajePropietario = porcentajePropietario;
        this.porcentajeChofer = porcentajeChofer;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public double getPorcentajePropietario() {
        return porcentajePropietario;
    }

    public void setPorcentajePropietario(double porcentajePropietario) {
        this.porcentajePropietario = porcentajePropietario;
    }

    public double getPorcentajeChofer() {
        return porcentajeChofer;
    }

    public void setPorcentajeChofer(double porcentajeChofer) {
        this.porcentajeChofer = porcentajeChofer;
    }

    public List<Taxi> getListaTaxis() {
        return listaTaxis;
    }

    public void setListaTaxis(List<Taxi> listaTaxis) {
        this.listaTaxis = listaTaxis;
    }
    }