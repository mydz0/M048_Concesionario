/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.concesionario;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author steph
 */
public class Concesionario {

    String nombre;
    List<Empleado> empleados;

    public Concesionario(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
    }

    public void trabajarTodos() {
        for (Empleado emp : empleados) {
            String trabajar = emp.trabajar();
            System.out.println(trabajar);
        }
    }

    public void mostrarSueldos() {
        for (Empleado emp : empleados) {
            double sueldo = emp.calcularSueldo();
            System.out.println(sueldo);
        }
    }

    public void mostrarPorTipo(String tipo) {
        System.out.println("Sueldos de " + tipo);
        boolean existe = false;
        for (Empleado emp : empleados) {
            if (emp.getTipo().equalsIgnoreCase(tipo)) {
                System.out.println(emp.getNombre() + "" + emp.calcularSueldo());
                existe = true;
            } 
        }
        
        if(!existe){
            System.out.println("No hay empleados");
        }
    }

}
