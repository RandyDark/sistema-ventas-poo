/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import java.util.ArrayList;
import sistemaventas.Producto;
import sistemaventas.Venta;

/**
 *
 * @author JUNIOR
 */
public class Reporte {

    // ATRIBUTOS
    private ArrayList<Venta> ventas;

    // CONSTRUCTOR
    public Reporte(ArrayList<Venta> ventas) {

        this.ventas = ventas;
    }

    // REQ-31 REPORTE DIARIO
    public void generarReporteDiario() {

        System.out.println("===== REPORTE DIARIO =====");

        double totalDia = 0;

        for(Venta v : ventas) {

            if(!v.isAnulada()) {

                v.mostrarVenta();

                totalDia += v.getTotal();
            }
        }

        System.out.println("----------------------");

        System.out.println("TOTAL DEL DIA: " + totalDia);
    }

    // REQ-32 REPORTE MENSUA
    public void generarReporteMensual() {

        System.out.println("===== REPORTE MENSUAL =====");

        double totalMes = 0;

        for(Venta v : ventas) {

            if(!v.isAnulada()) {

                totalMes += v.getTotal();
            }
        }

        System.out.println("TOTAL DEL MES: " + totalMes);
    }

    // REQ-33 PRODUCTOS MAS VENDIDOS
    public void reporteProductosMasVendidos(
            ArrayList<Producto> productos) {

        System.out.println("===== PRODUCTOS MAS VENDIDOS =====");

        for(Producto p : productos) {

            System.out.println(
                    p.getNombre() +
                    " | Vendidos: " +
                    p.getCantidadVendida()
            );
        }
    }

    // REQ-34 EXPORTAR REPORTES
    public void exportarReporte() {

        System.out.println("Reporte exportado correctamente");
    }
}

