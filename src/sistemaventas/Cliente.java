/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author JUNIOR
 */
public class Cliente extends Persona {

    // ATRIBUTO EXTRA
    private String correo;

    // CONSTRUCTOR VACIO
    public Cliente() {
    }

    // CONSTRUCTOR COMPLETO
    public Cliente(int id, String nombre,String telefono,String direccion, String correo) {

        super(id, nombre, telefono, direccion);

        this.correo = correo;
    }

    // GETTERS Y SETTERS

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // IMPLEMENTACION DEL METODO ABSTRACTO
    @Override
    public void mostrarDatos() {

        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Telefono: " + telefono);
        System.out.println("Direccion: " + direccion);
        System.out.println("Correo: " + correo);
    }
}