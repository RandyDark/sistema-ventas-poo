/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author JUNIOR
 */
public class Producto {

    // ATRIBUTOS
    private int idProducto;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    private int cantidadVendida;

    // CONSTRUCTOR VACIO
    public Producto() {
    }

    // CONSTRUCTOR COMPLETO
    public Producto(int idProducto, String nombre,String categoria, double precio, int stock) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;

        setPrecio(precio);
        setStock(stock);
    }

    // GETTERS Y SETTERS
    
    public int getCantidadVendida() {
    return cantidadVendida;
    
    }
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    // REQ-08
    public void setPrecio(double precio) {

        if(precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("ERROR: El precio debe ser mayor a cero");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {

        if(stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("ERROR: El stock no puede ser negativo");
        }
    }

    // METODOS
    // REQ-30
    public void aumentarVentas(int cantidad) {
        cantidadVendida += cantidad;
        
    }
    // REQ-07
    public void mostrarStock() {
        System.out.println("Stock disponible: " + stock);
    }

    // REQ-28
    public boolean stockBajo() {
        return stock <= 5;
    }

    // REQ-20
    public void disminuirStock(int cantidad) {

        if(cantidad > 0 && stock >= cantidad) {
            stock -= cantidad;
        } else {
            System.out.println("ERROR: Stock insuficiente");
        }
    }

    public void aumentarStock(int cantidad) {

        if(cantidad > 0) {
            stock += cantidad;
        } else {
            System.out.println("ERROR: Cantidad inválida");
        }
    }

    // MOSTRAR DATOS
    public void mostrarProducto() {

        System.out.println("ID: " + idProducto);
        System.out.println("Nombre: " + nombre);
        System.out.println("Categoria: " + categoria);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
    }
}
