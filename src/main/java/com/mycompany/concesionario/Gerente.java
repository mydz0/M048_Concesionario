/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionario;

/**
 *
 * @author steph
 */
public class Gerente extends Empleado {

    private double bonusGestion;
    private int horasTrabajo = 6;

    public Gerente(String nombre, double sueldoBase, int horasTrabajo, String tipo, double bonusGestion) {
        super(nombre, sueldoBase, horasTrabajo, tipo);
        this.bonusGestion = bonusGestion;
    }

    @Override
    public String getTipo() {
        return "gerente";
    }
    
    

    public double getBonusGestion() {
        return bonusGestion;
    }

    public void setBonusGestion(double bonusGestion) {
        this.bonusGestion = bonusGestion;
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
    public String trabajar() {
        return nombre + " el gerente está supervisando el concesionario y coordinando al equipo.";
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + bonusGestion;
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
