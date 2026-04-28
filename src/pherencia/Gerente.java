/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pherencia;

/**
 *
 * @author User
 */
public class Gerente extends Empleado {
    String departamento;

    public Gerente(String nombre, int edad, String dni, int id, double sueldo, String depto) {
        super(nombre, edad, dni, id, sueldo);
        this.departamento = depto;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " está coordinando el equipo de " + departamento);
    }
}
