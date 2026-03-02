/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionario;

/**
 *
 * @author steph
 */
public class Vendedor extends Empleado {
    private double comision = 400;

    public Vendedor(String nombre, double sueldoBase, int horasTrabajo, String tipo, double comision) {
        super(nombre, sueldoBase, horasTrabajo, tipo);
        this.comision = comision;
    }

    @Override
    public String getTipo() {
        return "vendedor";
    }

    
    public double getComision() {
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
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
        return nombre + " el vendedor está atendiendo a clientes y mostrando los coches.";
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + comision;
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
    
    
    
}
