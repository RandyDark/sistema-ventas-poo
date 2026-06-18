/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import Gestores.GestorClientes;
import Gestores.GestorVentas;
import Gestores.Inventario;
import sistemaventas.Cliente;
import sistemaventas.Empleado;
import sistemaventas.Producto;
import sistemaventas.Venta;

/**
 *
 * @author JUNIOR
 */
public class DatosIniciales {
    
    public static void cargar(GestorClientes gc, GestorVentas gv, Inventario in){
        //Clientes
        Cliente c1 = new Cliente(gc.generarId(),"Juan Perez","978881936","MzFlote16","Vainas@gmail.com");
        Cliente c2 = new Cliente(gc.generarId(),"Maria Rosa","123456789","AV Purca","Rosita@gmail.com");
        gc.registrarCliente(c1);
        gc.registrarCliente(c2);
        //Empleado
        Empleado e1 = new Empleado(1,"Carlos","897654312","Florencia","Encargado",1500);
        //Inventario
        Producto p1 = new Producto(in.generarId(),"Papaya","Fruta",5,100);
        Producto p2 = new Producto(in.generarId(),"Frugos del Valle","Refresco",1.5,100);
        in.registrarProducto(p1);
        in.registrarProducto(p2);
        
        //Ventas
        Venta v1 = new Venta(gv.generarId(),c1,e1);
        Venta v2 = new Venta(gv.generarId(),c2,e1);
        gv.registrarVenta(v1);
        gv.registrarVenta(v2);
    }
    
}
