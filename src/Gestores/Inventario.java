/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;


/**
 *
 * @author JUNIOR
 */
import java.util.ArrayList;
import sistemaventas.Producto;

public class Inventario {

    // COLECCION
    private ArrayList<Producto> productos;
    private int contadorId;

    // CONSTRUCTOR
    public Inventario() {
        productos = new ArrayList<>();
        contadorId = 1;
    }
    
    public int generarId() {

        return contadorId++;
    }
    // REQ-01 REGISTRAR PRODUCTO
    // REQ-09 EVITAR DUPLICADOS
    public ArrayList<Producto> getProductos() {
    return productos;
    
    }
    public void registrarProducto(Producto producto) {

        if(buscarProducto(producto.getNombre()) == null) {

            productos.add(producto);

            System.out.println("Producto registrado correctamente");

        } else {

            System.out.println("ERROR: Producto duplicado");
        }
    }

    // REQ-02 EDITAR PRODUCO
    public void editarProducto(int id, Producto nuevoProducto) {

        for(Producto p : productos) {

            if(p.getIdProducto() == id) {

                p.setNombre(nuevoProducto.getNombre());
                p.setCategoria(nuevoProducto.getCategoria());
                p.setPrecio(nuevoProducto.getPrecio());
                p.setStock(nuevoProducto.getStock());

                System.out.println("Producto editado correctamente");

                return;
            }
        }

        System.out.println("ERROR: Producto no encontrado");
    }

    // REQ-03 ELIMINAR PRODUCTO
    public void eliminarProducto(int id) {

        for(Producto p : productos) {

            if(p.getIdProducto() == id) {

                productos.remove(p);

                System.out.println("Producto eliminado");

                return;
            }
        }

        System.out.println("ERROR: Producto no encontrado");
    }

    // REQ-04 MOSTRAR PRODUCTOS
    public void mostrarProductos() {

        if(productos.isEmpty()) {

            System.out.println("No hay productos");

        } else {

            for(Producto p : productos) {

                System.out.println("------------------");

                p.mostrarProducto();
            }
        }
    }
    
    // REQ-05 BUSCAR PRODUCTO
    public Producto buscarProducto(String nombre) {

        for(Producto p : productos) {

            if(p.getNombre().equalsIgnoreCase(nombre)) {

                return p;
            }
        }

        return null;
    }

    // REQ-06 FILTRAR CATEGORIA
    public void filtrarCategoria(String categoria) {

        boolean encontrado = false;

        for(Producto p : productos) {

            if(p.getCategoria().equalsIgnoreCase(categoria)) {

                p.mostrarProducto();

                encontrado = true;
            }
        }

        if(!encontrado) {

            System.out.println("No existen productos en esa categoria");
        }
    }

    // REQ-27 MOSTRAR INVENTARIO
    public void mostrarInventario() {

        mostrarProductos();
    }
}