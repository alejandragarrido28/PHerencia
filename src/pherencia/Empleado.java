/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pherencia;

/**
 *
 * @author User
 */
public class Empleado extends Persona{
    protected int idEmpleado;
    protected double salario;

    public Empleado(String nombre, int edad, String dni, int idEmpleado, double salario) {
        super(nombre, edad, dni);
        this.idEmpleado = idEmpleado;
        this.salario = salario;
    }

    public void trabajar() {
        System.out.println(nombre + " está realizando tareas generales.");
    }
}
