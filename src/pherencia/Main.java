/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pherencia;

/**
 *
 * @author User
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Empleado> listaEmpleados = new ArrayList<>();

        Empleado emp1 = new Desarrollador("Alejandra", 21, "0801-1234", 101, 2500.0, "Java");
        Empleado emp2 = new Gerente("Carlos", 35, "0501-5678", 102, 4500.0, "IT");
        Empleado emp3 = new DesarrolladorSenior("Elena", 28, "0101-9101", 103, 3800.0, "Python", 8);

        listaEmpleados.add(emp1);
        listaEmpleados.add(emp2);
        listaEmpleados.add(emp3);

        System.out.println("--- Reporte de TechCorp ---");

        for (Empleado e : listaEmpleados) {
            System.out.println("ID: " + e.idEmpleado + " | Salario: $" + e.salario);
            e.trabajar(); // Cada uno trabaja de forma distinta según su clase real
            System.out.println("---------------------------");
        }
    }
    
}
