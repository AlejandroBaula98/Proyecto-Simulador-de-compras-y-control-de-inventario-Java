# Simulador de compras y control de inventario

Aplicación académica de escritorio en Java Swing que simula el registro de compradores, la creación de carritos y la validación de existencias. El menú permite seguir el flujo desde el ingreso de cantidades hasta los informes de compras.

## Cómo funciona

| Módulo | Implementación |
| --- | --- |
| Acceso | `InicioDeSesion` abre el menú tras validar una de las cuentas de prueba incluidas en el código. |
| Registro y carrito | `Registro` guarda usuarios, productos, precios y existencias en arreglos. Una matriz guarda la cantidad solicitada para cada combinación de usuario y producto. |
| Totales y existencias | `ProcesoDespliegue` suma las unidades solicitadas por producto, compara el total con las existencias y calcula el gasto de cada usuario. |
| Resumen e informes | `Visualizacion` muestra el detalle de cada carrito. `Informes` presenta resúmenes a partir de las cantidades y los totales almacenados. |

El estado del simulador se mantiene en memoria durante la sesión.

## Cómo ejecutarlo

1. Instale Java 21 y use un equipo con interfaz gráfica.
2. [Descargue el proyecto](https://raw.githubusercontent.com/AlejandroBaula98/Proyecto-Simulador-de-compras-y-control-de-inventario-Java/main/SimuladorDeCompras.rar), extraiga el archivo y abra una terminal en la carpeta `SimuladorDeCompras`.
3. Ejecute el siguiente comando.

   ```bash
   java -jar dist/SimuladordeComprasenL_nea.jar
   ```

Para revisar o compilar el código, abra esa carpeta en Apache NetBeans con JDK 21. La clase principal es `InicioDeSesion`, en `src/InicioDeSesion.java`. El mismo archivo contiene las cuentas locales de demostración.

## Recorrido de prueba

Ingrese con una cuenta de demostración. En la opción **1**, registre un comprador ficticio y agregue un producto. Vuelva al menú principal, ejecute la opción **2** para calcular el total y validar las existencias, y abra la opción **3** para revisar el resumen del carrito.****
