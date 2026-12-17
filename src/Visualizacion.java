/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aleja
 */
import javax.swing.JOptionPane;

public class Visualizacion {

    private String[] nombresUsuarios;
    private int[] totalGastadoUsuarios;
    private int cantidadUsuarios;
    private String[] productos;
    private int[][] cantidadesUsuarios;

    public Visualizacion(String[] nombresUsuarios,
                         int[] totalGastadoUsuarios,
                         int cantidadUsuarios,
                         String[] productos,
                         int[][] cantidadesUsuarios) {

        this.nombresUsuarios = nombresUsuarios;
        this.totalGastadoUsuarios = totalGastadoUsuarios;
        this.cantidadUsuarios = cantidadUsuarios;
        this.productos = productos;
        this.cantidadesUsuarios = cantidadesUsuarios;
    }

    public void mostrarInformacion() {

        String mensaje = "Resumen de compras de todos los usuarios\n\n";

        if (cantidadUsuarios == 0) {
            mensaje += "No hay usuarios registrados todavía.";
        } 
        else {
            for (int u = 0; u < cantidadUsuarios; u++) {

                mensaje += "Usuario: " + nombresUsuarios[u] + "\n";

                boolean comproAlgo = false;

                for (int p = 0; p < productos.length; p++) {
                    if (cantidadesUsuarios[u][p] > 0) {
                        mensaje += "  " + productos[p] + ": " + cantidadesUsuarios[u][p] + "\n";
                        comproAlgo = true;
                    }
                }

                if (!comproAlgo) {
                    mensaje += "  No compró productos\n";
                }

                mensaje += "  Total gastado: ₡" + totalGastadoUsuarios[u] + "\n\n";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }
}
