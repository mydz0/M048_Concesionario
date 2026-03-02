/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.concesionario;

import java.util.Scanner;

/**
 *
 * @author steph
 */
public class MainConcesionario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.printf("Introduce nombre del concesionario: ");
        String nConcesionario = sc.nextLine();
        Concesionario c = new Concesionario(nConcesionario);

        boolean exit = false;
        int opc = 0;
        do {
            System.out.println("Opciones");
            System.out.println("1. Crear empleado");
            System.out.println("2. Trabajar todos");
            System.out.println("3. Mostrar sueldo");
            System.out.println("4. Mostrar sueldo por tipo de empleado");
            System.out.println("5. Salir");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    crearEmpleado(c);
                    break;

                case 2:
                    c.trabajarTodos();
                    break;

                case 3:
                    c.mostrarSueldos();
                    break;

                case 4:
                    System.out.println("Introduzca tipo de empleado");
                    String tipo = sc.nextLine();
                    c.mostrarPorTipo(tipo);
                    
                    break;

                case 5:
                    exit = true;
                    break;
            }
        } while (!exit);

    }

    public static void crearEmpleado(Concesionario c) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Creacion de empleado...");
        System.out.println("Tipo de empleado\n1. Vendedor\n2. Mecanico\n3. Gerente");
        int tEmpleado = sc.nextInt();
        sc.nextLine();

        System.out.printf("Nombre: ");
        String nombre = sc.nextLine();

        switch (tEmpleado) {
            case 1:
                Empleado v = new Vendedor(nombre, 1200, 8, "vendedor",  400);
                System.out.println("Vendedor creado correctamente");
                c.agregarEmpleado(v);
                break;
            case 2:
                Empleado m = new Mecanico(nombre, 1200, 8,"mecanico", 500);
                System.out.println("Mecanico creado correctamente");
                c.agregarEmpleado(m);
                break;
            case 3:
                Empleado g = new Gerente(nombre, 1200, 6,"gerente",  1000);
                System.out.println("Gerente creado correctamente");
                c.agregarEmpleado(g);
                break;
            default:
                break;
        }

    }

}
