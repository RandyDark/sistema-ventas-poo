/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import java.util.ArrayList;
import sistemaventas.Venta;

/**
 *
 * @author JUNIOR
 */
public class GestorVentas {

    // HISTORIAL
    private ArrayList<Venta> ventas;
    private int contadorId;
    
    // CONSTRUCTOR
    public GestorVentas() {

        ventas = new ArrayList<>();
        contadorId = 1;
    }
    
     public int generarId() {

        return contadorId++;
    }
    public ArrayList<Venta> getVentas() {
    return ventas;
    
    }
    // REQ-17 REGISTRAR VENTA
    // REQ-22 HISTORIAL

    public void registrarVenta(Venta venta) {

        ventas.add(venta);

        System.out.println("Venta registrada");
    }

    // REQ-23 CONSULTAR VENTAS
    public void mostrarVentas() {

        if(ventas.isEmpty()) {

            System.out.println("No existen ventas");

        } else {

            for(Venta v : ventas) {

                System.out.println("----------------");

                v.mostrarVenta();
            }
        }
    }

    // BUSCAR VENTA
    public Venta buscarVenta(int id) {

        for(Venta v : ventas) {

            if(v.getIdVenta() == id) {

                return v;
            }
        }

        return null;
    }
    public void anularVenta(int id) {

        for(Venta v : ventas) {

            if(v.getIdVenta() == id) {
                v.anularVenta();

                return;
            }
        }
        System.out.println("Venta no encontrada");
    }
    
}
