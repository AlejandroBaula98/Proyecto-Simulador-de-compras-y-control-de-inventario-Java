/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;

public class Registro {

    //// Datos del usuario
    private String nombre;
    private String apellido;
    private String correo;

    //// Productos
    private String[] productos = {
            "Tablet",
            "Celular",
            "Micrófono",
            "Cámara",
            "Teclado",
            "Mouse",
            "Impresora",
            "Audífonos",
            "Laptop",
            "Monitor"
    };

    //// Precios
    private int[] precios = {
            160000,
            189000,
            23000,
            6000,
            9000,
            5000,
            65000,
            35000,
            450000,
            42000
    };

    //// Stock inicial
    private int[] stock = {
            5,5,5,5,5,
            5,5,5,5,5
    };

    //// Hasta 5 usuarios
    private String[] nombresUsuarios = new String[5];

    //// Carrito por usuario (5 usuarios × 10 productos)
    private int[][] cantidadesUsuarios = new int[5][10];

    //// Total gastado (lo completa ProcesoDespliegue)
    private int[] totalGastadoUsuarios = new int[5];

    private int contadorUsuarios = 0;


    //// Mini menú principal del módulo 1
    public void mostrarInformacion() {

        int opcion = 0;

        do {

            String menu = """
                1 Registrar usuario y su carrito de compras
                2 Salir al menú principal

                Elija una opción
                """;

            String entrada = JOptionPane.showInputDialog(menu);

            if (!esNumero(entrada)) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                continue;
            }

            opcion = Integer.parseInt(entrada);

            if (opcion == 1) {
                registrarUsuario();
                mostrarCarrito();
            }
            else if (opcion == 2) {
                JOptionPane.showMessageDialog(null, "Volviendo al menú principal");
            }
            else {
                JOptionPane.showMessageDialog(null, "Error");
            }

        } while (opcion != 2);
    }


    //// Registrar usuario
    private void registrarUsuario() {

        nombre = pedirTexto("Digite el nombre del usuario");
        apellido = pedirTexto("Digite el apellido del usuario");
        correo = pedirCorreo("Digite el correo electrónico del usuario");

        JOptionPane.showMessageDialog(null,
                "Usuario registrado correctamente\n\n"
                + "Nombre: " + nombre
                + "\nApellido: " + apellido
                + "\nCorreo: " + correo
        );

        if (contadorUsuarios < 5) {
            nombresUsuarios[contadorUsuarios] = nombre;
            contadorUsuarios++;
        }
    }


    //// Carrito
    private void mostrarCarrito() {

        int opcion = 0;
        int usuarioIndex = contadorUsuarios - 1;

        do {

            String menu = "Carrito de compras\n\n";

            for (int i = 0; i < productos.length; i++) {
                menu += (i + 1) + " " + productos[i] + "\n";
            }

            menu += "\n11 Salir al módulo\n\nElija una opción";

            String entrada = JOptionPane.showInputDialog(menu);

            if (!esNumero(entrada)) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                continue;
            }

            opcion = Integer.parseInt(entrada);

            if (opcion >= 1 && opcion <= 10) {
                agregarProducto(usuarioIndex, opcion - 1);
            }
            else if (opcion == 11) {

                String mensaje = "Carrito del usuario\n\n";

                boolean vacio = true;

                for (int i = 0; i < productos.length; i++) {
                    if (cantidadesUsuarios[usuarioIndex][i] > 0) {
                        vacio = false;
                        mensaje += productos[i] + ": " +
                                cantidadesUsuarios[usuarioIndex][i] + "\n";
                    }
                }

                if (vacio) {
                    mensaje += "No agregó productos\n";
                }

                JOptionPane.showMessageDialog(null, mensaje);
            }
            else {
                JOptionPane.showMessageDialog(null, "Error");
            }

        } while (opcion != 11);
    }


    //// Agregar producto
    private void agregarProducto(int usuarioIndex, int indice) {

        String nombreProducto = productos[indice];

        while (true) {

            String entrada = JOptionPane.showInputDialog(
                    "Cuántos desea de " + nombreProducto + " máximo 5"
            );

            if (!esNumero(entrada)) {
                JOptionPane.showMessageDialog(null, "Ingrese solo números");
                continue;
            }

            int cantidad = Integer.parseInt(entrada);

            if (cantidad < 1 || cantidad > 5) {
                JOptionPane.showMessageDialog(null, "Debe ser entre 1 y 5");
                continue;
            }

            cantidadesUsuarios[usuarioIndex][indice] += cantidad;

            JOptionPane.showMessageDialog(null,
                    "Se agregaron " + cantidad + " " + nombreProducto);

            return;
        }
    }


    //// Verificar si es número
    private boolean esNumero(String texto) {
        if (texto == null || texto.isEmpty()) return false;
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return false;
        }
        return true;
    }


    //// Pedir texto
    private String pedirTexto(String mensaje) {

        while (true) {

            String entrada = JOptionPane.showInputDialog(mensaje);

            if (entrada == null || entrada.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error");
                continue;
            }

            return entrada;
        }
    }


    //// Pedir correo
    private String pedirCorreo(String mensaje) {

        while (true) {

            String entrada = JOptionPane.showInputDialog(mensaje);

            if (entrada == null || entrada.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error");
                continue;
            }

            return entrada;
        }
    }


    //// Getters
    public String[] getProductos() {
        return productos;
    }

    public int[] getPrecios() {
        return precios;
    }

    public int[][] getCantidadesUsuarios() {
        return cantidadesUsuarios;
    }

    public String[] getNombresUsuarios() {
        return nombresUsuarios;
    }

    public int getContadorUsuarios() {
        return contadorUsuarios;
    }

    public int[] getStock() {
        return stock;
    }

    public int[] getTotalGastadoUsuarios() {
        return totalGastadoUsuarios;
    }
}
