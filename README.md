# Simulador de compras y control de inventario

Aplicación académica de escritorio desarrollada en Java Swing. Permite crear carritos para varios compradores, calcular el importe de cada compra y comprobar si el inventario cubre la demanda total.

## Cómo funciona

| Etapa | Qué hace el sistema | Clase |
| --- | --- | --- |
| Inicio de sesión | Valida una cuenta de demostración y abre el menú principal. | `InicioDeSesion` |
| Registro y carrito | Registra al comprador y almacena las cantidades que solicita de cada producto. | `Registro` |
| Totales y existencias | Suma las cantidades solicitadas por producto entre todos los carritos, las compara con el inventario y calcula el importe de cada compra. | `ProcesoDespliegue` |
| Resumen e informes | Muestra el detalle de los carritos y reúne las cantidades y los importes de la sesión. | `Visualizacion` e `Informes` |

## Cómo se representan los datos

El catálogo, los precios y las existencias se guardan en arreglos. Los carritos se representan con una **matriz de cantidades**. Cada fila corresponde a un comprador y cada columna a un producto. Al sumar una columna, el programa obtiene la demanda total de ese producto. Al multiplicar las cantidades de una fila por sus respectivos precios, calcula el importe de la compra.

Los datos se mantienen en memoria durante la sesión.

## Cómo ejecutarlo

**Requisito:** Java 21 y un equipo con interfaz gráfica.

1. [Descargue el proyecto](https://raw.githubusercontent.com/AlejandroBaula98/Proyecto-Simulador-de-compras-y-control-de-inventario-Java/main/SimuladorDeCompras.rar) y extraiga el archivo.
2. Abra una terminal en la carpeta `SimuladorDeCompras`.
3. Ejecute el siguiente comando.

   ```bash
   java -jar dist/SimuladordeComprasenL_nea.jar
   ```

Las cuentas de demostración están definidas en `src/InicioDeSesion.java`. Para revisar o compilar el código, abra la carpeta del proyecto en Apache NetBeans con JDK 21 y ejecute la clase `InicioDeSesion`.

## Recorrido de prueba

1. Ingrese con una cuenta de demostración.
2. En la opción **1**, registre dos compradores ficticios y agregue un mismo producto a ambos carritos.
3. Vuelva al menú principal y seleccione la opción **2**. Compruebe que el programa compara la cantidad combinada con las existencias y calcula el importe de cada carrito cuando hay stock suficiente.
4. Abra la opción **3** para consultar el resumen de compra o la opción **4** para revisar los informes.
