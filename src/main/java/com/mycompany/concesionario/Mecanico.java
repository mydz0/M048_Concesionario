/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionario;

/**
 *
 * @author steph
 */
public class Mecanico extends Empleado {

    private double bonoReparacion = 500;

    public Mecanico(String nombre, double sueldoBase, int horasTrabajo, String tipo, double bonoReparacion) {
        super(nombre, sueldoBase, horasTrabajo, tipo);
        this.bonoReparacion = bonoReparacion;

    }

    @Override
    public String getTipo() {
        return "mecanico";
    }
    
    

    public double getBonoReparacion() {
        return bonoReparacion;
    }

    public void setBonoReparacion(double bonoReparacion) {
        this.bonoReparacion = bonoReparacion;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public double getSueldoBase() {
        return sueldoBase;
    }

    @Override
    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    @Override
    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    @Override
    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }

    @Override
    public String trabajar() {
        return nombre + " el mecánico está revisando y reparando los coches.";
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + bonoReparacion;
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
