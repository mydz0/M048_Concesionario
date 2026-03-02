/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionario;

/**
 *
 * @author steph
 */
public abstract class Empleado implements Trabajo {
    protected String nombre;
    protected double sueldoBase = 1200;
    protected int horasTrabajo = 8;
    protected String tipo;

    public Empleado(String nombre, double sueldoBase, int horasTrabajo, String tipo) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horasTrabajo = horasTrabajo;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }
    
    
}
