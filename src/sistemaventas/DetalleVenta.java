/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author JUNIOR
 */
public class DetalleVenta {

    // ATRIBUTOS
    private Producto producto;
    private int cantidad;
    private double subtotal;

    // CONSTRUCTOR
    public DetalleVenta(Producto producto, int cantidad) {

        this.producto = producto;

        setCantidad(cantidad);

        calcularSubtotal();
    }

    // GETTERS Y SETTERS

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    // REQ-26 VALIDAR CANTIDADES POSITIVAS
    public void setCantidad(int cantidad) {

        if(cantidad > 0) {

            this.cantidad = cantidad;

        } else {

            System.out.println("ERROR: Cantidad inválida");
        }
    }

    public double getSubtotal() {
        return subtotal;
    }

    // REQ-19 CALCULAR SUBTOTAL
    public void calcularSubtotal() {

        subtotal = producto.getPrecio() * cantidad;
    }

    // MOSTRAR DETALLE
    public void mostrarDetalle() {

        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + subtotal);
    }
}
