/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author JUNIOR
 */
public class Empleado extends Persona {

    // ATRIBUTOS
    private String cargo;
    private double sueldo;

    // CONSTRUCTOR VACIO
    public Empleado() {
    }

    // CONSTRUCTOR COMPLETO
    public Empleado(int id, String nombre,String telefono,String direccion, String cargo,double sueldo) {

        super(id, nombre, telefono, direccion);

        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    // GETTERS Y SETTERS

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {

        if(sueldo > 0) {

            this.sueldo = sueldo;

        } else {

            System.out.println("ERROR: Sueldo inválido");
        }
    }

    // IMPLEMENTACION DEL METODO ABSTRACTO
    @Override
    public void mostrarDatos() {

        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Telefono: " + telefono);
        System.out.println("Direccion: " + direccion);
        System.out.println("Cargo: " + cargo);
        System.out.println("Sueldo: " + sueldo);
    }
}
