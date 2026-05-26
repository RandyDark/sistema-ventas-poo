/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package App;

import sistemaventas.Cliente;
import sistemaventas.DetalleVenta;
import sistemaventas.Empleado;
import Gestores.GestorClientes;
import Gestores.GestorVentas;
import Gestores.Inventario;
import Gestores.Reporte;
import java.util.Scanner;
import sistemaventas.Producto;
import sistemaventas.Venta;

/**
 *
 * @author JUNIOR
 */
public class SistemaVentas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // GESTORES
        Inventario inventario = new Inventario();
        GestorClientes gestorClientes = new GestorClientes();
        GestorVentas gestorVentas = new GestorVentas();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE VENTAS =====");

            System.out.println("1. Gestion Productos");
            System.out.println("2. Gestion Clientes");
            System.out.println("3. Gestion Ventas");
            System.out.println("4. Reportes");
            System.out.println("5. Salir");

            System.out.print("Seleccione: ");

            opcion = sc.nextInt();

            switch(opcion) {

                // PRODUCTOS
                case 1:

                    int opProducto;

                    do {

                        System.out.println("\n--- PRODUCTOS ---");
                        System.out.println("1. Registrar");
                        System.out.println("2. Mostrar");
                        System.out.println("3. Buscar");
                        System.out.println("4. Eliminar");
                        System.out.println("5. Volver");

                        System.out.print("Seleccione: ");

                        opProducto = sc.nextInt();
                        sc.nextLine();
                        switch(opProducto) {

                            // REGISTRAR
                            case 1:

                                int productoId = inventario.generarId();
                                System.out.println("ID "+ productoId);
                                System.out.print("Nombre: ");
                                String nombre = sc.nextLine();
                                System.out.print("Categoria: ");
                                String categoria = sc.nextLine();
                                System.out.print("Precio: ");
                                double precio = sc.nextDouble();
                                System.out.print("Stock: ");
                                int stock = sc.nextInt();

                                Producto producto = new Producto(productoId,nombre,categoria,precio,stock);

                                inventario.registrarProducto(producto);

                                break;

                            // MOSTRAR
                            case 2:

                                inventario.mostrarProductos();

                                break;

                            // BUSCAR
                            case 3:

                                sc.nextLine();

                                System.out.print("Nombre producto: " );
                                String buscar = sc.nextLine();
                                Producto encontrado = inventario.buscarProducto(buscar);

                                if(encontrado != null) {

                                    encontrado.mostrarProducto();

                                } else {

                                    System.out.println("Producto no encontrado");
                                }

                                break;

                            // ELIMINAR
                            case 4:

                                System.out.print("ID producto: ");
                                int eliminar = sc.nextInt();
                                inventario.eliminarProducto(eliminar);

                                break;
                        }

                    } while(opProducto != 5);

                    break;

                // CLIENTES
                case 2:

                    int opCliente;

                    do {

                        System.out.println("\n--- CLIENTES ---");

                        System.out.println("1. Registrar");
                        System.out.println("2. Mostrar");
                        System.out.println("3. Buscar");
                        System.out.println("4. Eliminar");
                        System.out.println("5. Volver");

                        System.out.print("Seleccione: ");

                        opCliente = sc.nextInt();
                        sc.nextLine();

                        switch(opCliente) {

                            case 1:

                                int idCliente = gestorClientes.generarId();
                                System.out.println("ID " + idCliente);
                                System.out.print("Nombre: ");
                                String nombreCliente = sc.nextLine();
                                System.out.print("Telefono: ");
                                String telefono = sc.nextLine();
                                System.out.print("Direccion: ");
                                String direccion = sc.nextLine();
                                System.out.print("Correo: ");
                                String correo = sc.nextLine();
                                Cliente cliente =new Cliente(idCliente,nombreCliente,telefono,direccion,correo);
                                gestorClientes.registrarCliente(cliente);
                                break;

                            case 2:

                                gestorClientes.mostrarClientes();

                                break;

                            case 3:

                                sc.nextLine();
                                System.out.print( "Nombre cliente: ");
                                String buscarCliente = sc.nextLine();
                                Cliente encontradoCliente = gestorClientes.buscarCliente(buscarCliente);
                                if(encontradoCliente != null) {

                                    encontradoCliente.mostrarDatos();

                                } else {

                                    System.out.println( "Cliente no encontrado");
                                }

                                break;

                            case 4:

                                System.out.print("ID cliente: ");
                                int eliminarCliente =sc.nextInt();
                                gestorClientes.eliminarCliente(eliminarCliente);

                                break;
                        }

                    } while(opCliente != 5);

                    break;
                   
                // VENTAS
                case 3:

                    int opVenta;

                    do {

                        System.out.println("\n--- VENTAS ---");

                        System.out.println("1. Registrar venta");
                        System.out.println("2. Mostrar ventas");
                        System.out.println("3. Anular venta");
                        System.out.println("4. Volver");

                        System.out.print("Seleccione: ");

                        opVenta = sc.nextInt();
                        sc.nextLine();

                        switch(opVenta) {

                             // REGISTRAR VENTA
                            case 1:
                                
                                System.out.println("\n--- REGISTRAR VENTA ---");
                                int idVenta = gestorVentas.generarId();

                                System.out.println("ID " + idVenta);
                                System.out.print("Nombre Cliente: ");
                                String nombreClienteVenta = sc.nextLine();
                                Cliente clienteVenta = gestorClientes.buscarCliente(nombreClienteVenta);

                                if(clienteVenta == null) {

                                    System.out.println("Cliente no encontrado");
                                break;
                                }

                                // EMPLEADO FIJO
                                Empleado empleado =
                                    new Empleado(
                                            1,
                                            "Carlos",
                                            "999888777",
                                            "Trujillo",
                                            "Vendedor",
                                            1800
                                );

                                Venta venta = new Venta(idVenta,clienteVenta,empleado);
                                int seguir;

                                do {

                                    System.out.print("Producto: ");
                                    String nombreProducto = sc.nextLine();
                                    Producto productoVenta = inventario.buscarProducto(nombreProducto);
                                    if(productoVenta != null) {
                                        
                                        System.out.print("Cantidad: ");
                                        int cantidad = sc.nextInt();
                                        sc.nextLine();
                                        DetalleVenta detalle =new DetalleVenta(productoVenta,cantidad);
                                        venta.agregarDetalle(detalle);

                                    } else {

                                        System.out.println("Producto no encontrado");
                                    }

                                        System.out.println("1. Agregar otro producto");
                                        System.out.println("2. Finalizar venta");
                                        seguir = sc.nextInt();
                                        sc.nextLine();

                                } while(seguir == 1);gestorVentas.registrarVenta(venta);
                                    venta.generarComprobante();

                                break;

                            // MOSTRAR VENTAS
                            case 2:
                                
                                gestorVentas.mostrarVentas();
                                break;

                            // ANULAR VENTA
                            case 3:

                            System.out.print("ID venta: ");
                            int idAnular = sc.nextInt();
                            gestorVentas.anularVenta(idAnular);

                                break;
                        }

                    } while(opVenta != 4);

                        break;
                    
                // REPORTES
                case 4:

                    Reporte reporte = new Reporte(gestorVentas.getVentas());
                    System.out.println("\n--- REPORTES ---");
                    System.out.println("1. Reporte diario");
                    System.out.println("2. Reporte mensual");
                    System.out.println("3. Productos mas vendidos");

                    int opReporte = sc.nextInt();
                    switch(opReporte) {

                        case 1:

                            reporte.generarReporteDiario();

                            break;

                        case 2:

                            reporte.generarReporteMensual();

                            break;

                        case 3:

                            reporte.reporteProductosMasVendidos(inventario.getProductos() );

                            break;
                    }

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println( "Opcion inválida");
            }

        } while(opcion != 5);
    }

}
