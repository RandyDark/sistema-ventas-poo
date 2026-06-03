/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author JUNIOR
 */
public abstract class Persona {

    // ATRIBUTOS
    protected int id;
    protected String nombre;
    protected String telefono;
    protected String direccion;

    // CONSTRUCTOR VACIO
    public Persona() {
    }

    // CONSTRUCTOR COMPLETO
    public Persona(int id, String nombre,
                    String telefono, String direccion) {

        this.id = id;
        this.nombre = nombre;
        this.telefono= telefono;
        //setTelefono(telefono);

        this.direccion = direccion;
    }

    // GETTERS Y SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    // REQ-15 VALIDAR TELEFONO
    public void setTelefono(String telefono) {

        if(telefono.matches("\\d{9}")) {

            this.telefono = telefono;

        } else {

            System.out.println("ERROR: Telefono inválido");
        }
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // METODO ABSTRACTO
    public abstract void mostrarDatos();
}
