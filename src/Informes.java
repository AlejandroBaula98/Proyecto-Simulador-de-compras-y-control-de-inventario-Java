/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aleja
 */
import javax.swing.JOptionPane;

public class Informes {

    /// data necesaria
    private String[] productos;
    private int[] precios;
    private int[][] cantidadesUsuarios;
    private String[] nombresUsuarios;
    private int[] totalGastadoUsuarios;
    private int contadorUsuarios;

    public Informes(String[] productos,
                    int[] precios,
                    int[][] cantidadesUsuarios,
                    String[] nombresUsuarios,
                    int[] totalGastadoUsuarios,
                    int contadorUsuarios) {

        this.productos = productos;
        this.precios = precios;
        this.cantidadesUsuarios = cantidadesUsuarios;

        this.nombresUsuarios = nombresUsuarios;
        this.totalGastadoUsuarios = totalGastadoUsuarios;
        this.contadorUsuarios = contadorUsuarios;
    }

    public void mostrarInformacion() {

        int opcion = 0;

        do {

            String menu = """
                Informes

                1 Total gastado por usuario
                2 Productos más comprados
                3 Salir al menú principal

                Elija una opción
                """;

            String entrada = JOptionPane.showInputDialog(menu);

            if (entrada == null) break;

            if (!esNumero(entrada)) {
                JOptionPane.showMessageDialog(null, "Error.");
                continue;
            }

            opcion = Integer.parseInt(entrada);

            if (opcion == 1) {
                informeTotalGastado();
            }
            else if (opcion == 2) {
                informeProductosMasComprados(); 
            }
            else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, "Volviendo al menú principal.");
            }
            else {
                JOptionPane.showMessageDialog(null, "Error.");
            }

        } while (opcion != 3);
    }

    private int[] sumarArreglos(int[] a, int[] b) {

        int[] resultado = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[i] + b[i];
        }

        return resultado;
    }

    //// Informe del total gastado por usuario
    private void informeTotalGastado() {

        if (contadorUsuarios == 0) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados.");
            return;
        }

        String mensaje = "Total gastado por usuario:\n\n";

        for (int i = 0; i < contadorUsuarios; i++) {

            if (nombresUsuarios[i] != null) {
                int total = totalGastadoUsuarios[i];
                mensaje += nombresUsuarios[i] + ": ₡" + total + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }
    private void informeProductosMasComprados() {

        //// Sumar cantidades
        int[] comprasTotales = new int[productos.length];

        for (int u = 0; u < contadorUsuarios; u++) {
            comprasTotales = sumarArreglos(comprasTotales, cantidadesUsuarios[u]);
        }

        //// Buscar la mayor cantidad vendida
        int mayor = 0;

        for (int p = 0; p < productos.length; p++) {
            if (comprasTotales[p] > mayor) {
                mayor = comprasTotales[p];
            }
        }

        String mensaje = "Productos más comprados:\n\n";

        if (mayor == 0) {
            mensaje += "No se han comprado productos.";
        } else {
            for (int p = 0; p < productos.length; p++) {
                if (comprasTotales[p] == mayor) {
                    mensaje += productos[p] + " con " + mayor + " unidades vendidas.\n";
                }
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }

    private boolean esNumero(String texto) {
        if (texto == null || texto.isEmpty()) return false;

        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return false;
        }
        return true;
    }
}
