/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pherencia;

/**
 *
 * @author User
 */
public class Desarrollador extends Empleado {
    String lenguajePrincipal;

    public Desarrollador(String nombre, int edad, String dni, int id, double sueldo, String lenguaje) {
        super(nombre, edad, dni, id, sueldo);
        this.lenguajePrincipal = lenguaje;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " está escribiendo código en " + lenguajePrincipal);
    }
}
