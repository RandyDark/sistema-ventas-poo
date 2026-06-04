/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

import java.util.ArrayList;

/**
 *
 * @author JUNIOR
 */
public class Venta {

    // ATRIBUTOS
    private int idVenta;
    private Cliente cliente;
    private Empleado empleado;
    private ArrayList<DetalleVenta> detalles;
    private double total;
    private boolean anulada;

    // CONSTRUCTOR
    public Venta(int idVenta,Cliente cliente, Empleado empleado) {

        this.idVenta = idVenta;
        this.cliente = cliente;
        this.empleado = empleado;
        detalles = new ArrayList<>();
        total = 0;
        anulada = false;
    }

    // GETTERS

    public int getIdVenta() {
        return idVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public double getTotal() {
        return total;
    }

    public boolean isAnulada() {
        return anulada;
    }

    public ArrayList<DetalleVenta> getDetalles() {
        return detalles;
    }
    
    // REQ-18 AGREGAR MULTIPLES PRODUCTOS
    // REQ-25 VALIDAR STOCK
    public void agregarDetalle(DetalleVenta detalle) {

    Producto producto = detalle.getProducto();

    int cantidad = detalle.getCantidad();

    // REQ-25 VALIDAR STOCK
    if(producto.getStock() >= cantidad) {

        detalles.add(detalle);

        // REQ-20 ACTUALIZAR STOCK
        producto.disminuirStock(cantidad);

        // REQ-30 PRODUCTOS MAS VENDIDOS
        producto.aumentarVentas(cantidad);

        // REQ-19 RECALCULAR TOTAL
        calcularTotal();

        System.out.println("Producto agregado");

    } else {

        System.out.println("ERROR: Stock insuficiente");
    }
}

    // REQ-19 CALCULAR TOTAL
    public void calcularTotal() {

        total = 0;

        for(DetalleVenta d : detalles) {

            total += d.getSubtotal();
        }
    }

    // REQ-21 GENERAR COMPROBANTE
    public void generarComprobante() {

        System.out.println("========= COMPROBANTE =========");

        System.out.println("Venta N: " + idVenta);

        System.out.println("Cliente: " + cliente.getNombre());

        System.out.println("Empleado: " + empleado.getNombre());

        System.out.println("--------------------------------");

        for(DetalleVenta d : detalles) {

            d.mostrarDetalle();

            System.out.println("----------------");
        }

        System.out.println("TOTAL: " + total);

        System.out.println("================================");
    }

    // REQ-24 ANULAR VENTA
    public void anularVenta() {

        anulada = true;

        // DEVOLVER STOCK
        for(DetalleVenta d : detalles) {

        Producto producto = d.getProducto();
        int cantidad = d.getCantidad();
            producto.aumentarStock(cantidad);
        }

        System.out.println("Venta anulada correctamente");
    }

    // MOSTRAR VENTA
    public void mostrarVenta() {

        System.out.println("Venta: " + idVenta);

        System.out.println("Cliente: " + cliente.getNombre());

        System.out.println("Empleado: " + empleado.getNombre());

        System.out.println("Total: " + total);

        System.out.println("Estado: " + (anulada ? "ANULADA" : "ACTIVA"));
    }
}