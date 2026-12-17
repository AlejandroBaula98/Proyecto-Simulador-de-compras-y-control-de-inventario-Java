/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;

public class ProcesoDespliegue {

    private String[] productos;
    private int[] precios;
    private int[][] cantidadesUsuarios;
    private int[] stock;
    private String[] nombresUsuarios;
    private int contadorUsuarios;

    private int[] totalGastadoUsuarios; 

    public ProcesoDespliegue(String[] productos,
                             int[] precios,
                             int[][] cantidadesUsuarios,
                             int[] stock,
                             String[] nombresUsuarios,
                             int contadorUsuarios,
                             int[] totalGastadoUsuarios) {

        this.productos = productos;
        this.precios = precios;
        this.cantidadesUsuarios = cantidadesUsuarios;
        this.stock = stock;
        this.nombresUsuarios = nombresUsuarios;
        this.contadorUsuarios = contadorUsuarios;
        this.totalGastadoUsuarios = totalGastadoUsuarios; 
    }

    public void mostrarInformacion() {

        //// Cantidad vendida por producto
        int[] ventasTotales = new int[productos.length];

        for (int u = 0; u < contadorUsuarios; u++) {
            for (int p = 0; p < productos.length; p++) {
                ventasTotales[p] += cantidadesUsuarios[u][p];
            }
        }

        //// Validación de stock
        String erroresStock = "";

        for (int p = 0; p < productos.length; p++) {
            if (ventasTotales[p] > stock[p]) {
                erroresStock += productos[p] + " supera el stock disponible\n";
            }
        }

        if (!erroresStock.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Errores en el stock\n\n" + erroresStock);
            return;
        }

        //// Calcular total gastado por usuario
        for (int u = 0; u < contadorUsuarios; u++) {

            int total = 0;

            for (int p = 0; p < productos.length; p++) {
                total += cantidadesUsuarios[u][p] * precios[p];
            }

            totalGastadoUsuarios[u] = total;
        }

        //// Stock restante
        int[] stockRestante = new int[productos.length];

        for (int p = 0; p < productos.length; p++) {
            stockRestante[p] = stock[p] - ventasTotales[p];
        }

        //// Mostrar resumen
        String mensaje = "Cálculo de totales y stock\n\n";

        for (int p = 0; p < productos.length; p++) {
            mensaje += productos[p]
                    + "\nVendidos: " + ventasTotales[p]
                    + "\nDisponibles: " + stockRestante[p]
                    + "\n\n";
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }
}
