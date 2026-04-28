/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pherencia;

/**
 *
 * @author User
 */
public class DesarrolladorSenior extends Desarrollador {
    int aniosExperiencia;

    public DesarrolladorSenior(String nombre, int edad, String dni, int id, double sueldo, String lenguaje, int anios) {
        super(nombre, edad, dni, id, sueldo, lenguaje);
        this.aniosExperiencia = anios;
    }

    @Override
    public void trabajar() {
        super.trabajar();
        System.out.println(nombre + " también está dando mentoría por sus " + aniosExperiencia + " años de experiencia.");
    }
}
