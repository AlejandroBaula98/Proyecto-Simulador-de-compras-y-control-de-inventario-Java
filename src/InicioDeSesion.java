/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Inicio de Sesion
import javax.swing.JOptionPane;
public class InicioDeSesion {

    public static void main(String[] args) {
        // Usuarios y claves 
        // admin  123
        // Alejandro  4321
        // Profesora 1245
        // Samantha  1357
       

        JOptionPane.showMessageDialog(null, "¡Bienvenido al sistema!");

        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && !acceso) {
            String usuario = JOptionPane.showInputDialog("Ingrese su usuario:");
            String clave = JOptionPane.showInputDialog("Ingrese su clave:");

            if (usuario == null || clave == null) {
                JOptionPane.showMessageDialog(null, "Debe ingresar usuario y clave.");
                intentos++;
                continue;
            }

            // Validación de usuario admin
            if (usuario.equals("admin") && clave.equals("123")) {
                JOptionPane.showMessageDialog(null, "Acceso concedido. ¡Bienvenido administrador!");
                acceso = true;

            // Validación de usuarios del grupo
            } else if (usuario.equals("Alejandro") && clave.equals("4321") ||
                       usuario.equals("Profesora") && clave.equals("1245") ||
                       usuario.equals("Samantha") && clave.equals("1357")) {
                JOptionPane.showMessageDialog(null, "Acceso concedido. ¡Bienvenido " + usuario + "!");
                acceso = true;

            } else {
                intentos++;
                JOptionPane.showMessageDialog(null, "Usuario o clave incorrectos. Intento " + intentos + " de 3.");
            }
        }

        if (!acceso) {
            JOptionPane.showMessageDialog(null, "Se agotaron los intentos. El programa se cerrará.");
            System.exit(0);
        }
    Registro registro = new Registro();
    int opcion = 0;
    /// Ahora ya loggeado vamos a hacer un Menu para los diferentes modulos
     do {

            String menu = """
                 MENÚ PRINCIPAL
                1. Registro y carrito de compras
                2. Cálculo de totales y validación de stock
                3. Visualización del resumen de compra
                4. Informes
                5. Salida
                Elija una opción:
                """;

            String entrada = JOptionPane.showInputDialog(menu);

            if (entrada == null) {
                JOptionPane.showMessageDialog(null, "Saliendo del sistema.");
                break;
            }
            if (entrada.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número.");
                continue;
            }
            boolean esNumero = true;

            for (int i = 0; i < entrada.length(); i++) {
                if (!Character.isDigit(entrada.charAt(i))) {
                    esNumero = false;
                    break;
                }
            }
            if (!esNumero) {
                JOptionPane.showMessageDialog(null, "Ingrese solo números.");
                continue;
            }
            opcion = Integer.parseInt(entrada);

  if (opcion == 1) {
    registro.mostrarInformacion();
}
else if (opcion == 2) {

 ProcesoDespliegue proceso = new ProcesoDespliegue(
        registro.getProductos(),
        registro.getPrecios(),
        registro.getCantidadesUsuarios(),
        registro.getStock(),
        registro.getNombresUsuarios(),
        registro.getContadorUsuarios(),
        registro.getTotalGastadoUsuarios() 
);
    proceso.mostrarInformacion();

}
else if (opcion == 3) {

   Visualizacion visual = new Visualizacion(
    registro.getNombresUsuarios(),
    registro.getTotalGastadoUsuarios(),
    registro.getContadorUsuarios(),
    registro.getProductos(),
    registro.getCantidadesUsuarios()
);

    visual.mostrarInformacion();
}
else if (opcion == 4) {

    Informes informes = new Informes(
        registro.getProductos(),
        registro.getPrecios(),
        registro.getCantidadesUsuarios(),
        registro.getNombresUsuarios(),
        registro.getTotalGastadoUsuarios(),
        registro.getContadorUsuarios()
    );

    informes.mostrarInformacion();
}

    else if (opcion == 5) {
                JOptionPane.showMessageDialog(null, "Saliendo del sistema.");
            }
            else {
                JOptionPane.showMessageDialog(null, "Error.");
            }
        } while (opcion != 5); 
    } 
} 