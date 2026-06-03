/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import java.util.ArrayList;
import sistemaventas.Cliente;

/**
 *
 * @author JUNIOR
 */
public class GestorClientes {

    // COLECCION
    private ArrayList<Cliente> clientes;
    private int contadorId;

    // CONSTRUCTOR
    public GestorClientes() {

        clientes = new ArrayList<>();
        contadorId = 1;
    }
    
    public int generarId() {

        return contadorId++;
    }
    public ArrayList<Cliente> getClientes() {
    return clientes;
    }
    
    // REQ-10 REGISTRAR CLIENTE
    // REQ-16 EVITAR DUPLICADOS
    public void registrarCliente(Cliente cliente) {

        if(buscarCliente(cliente.getNombre()) == null) {

            clientes.add(cliente);

            System.out.println("Cliente registrado correctamente");

        } else {

            System.out.println("ERROR: Cliente duplicado");
        }
    }

    // REQ-11 EDITAR CLIENTE
    public void editarCliente(int id, Cliente nuevoCliente) {

        for(Cliente c : clientes) {

            if(c.getId() == id) {

                c.setNombre(nuevoCliente.getNombre());
                c.setTelefono(nuevoCliente.getTelefono());
                c.setDireccion(nuevoCliente.getDireccion());
                c.setCorreo(nuevoCliente.getCorreo());

                System.out.println("Cliente editado correctamente");

                return;
            }
        }

        System.out.println("ERROR: Cliente no encontrado");
    }

    // REQ-12 ELIMINAR CLIENTE
    public void eliminarCliente(int id) {

        for(Cliente c : clientes) {

            if(c.getId() == id) {

                clientes.remove(c);

                System.out.println("Cliente eliminado");

                return;
            }
        }

        System.out.println("ERROR: Cliente no encontrado");
    }

    // REQ-13 MOSTRAR CLIENTES
    public void mostrarClientes() {

        if(clientes.isEmpty()) {

            System.out.println("No hay clientes registrados");

        } else {

            for(Cliente c : clientes) {

                System.out.println("------------------");

                c.mostrarDatos();
            }
        }
    }

    // REQ-14 BUSCAR CLIENTE
    public Cliente buscarCliente(String nombre) {

        for(Cliente c : clientes) {

            if(c.getNombre().equalsIgnoreCase(nombre)) {

                return c;
            }
        }

        return null;
    }
}