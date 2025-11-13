package ar.com.gmeventas.util;

import ar.com.gmeventas.entities.Producto;

/**
 *
 * @author MARIO
 */
public class UtilProducto {

    public static Double getPrecioByLista(Producto producto, Integer lista) {
        Double precio = 0.0;
        switch (lista) {
            case 1:
                precio = producto.getPrecio1();
                break;
            case 2:
                precio = producto.getPrecio2();
                break;
            case 3:
                precio = producto.getPrecio3();
                break;
            case 4:
                precio = producto.getPrecio4();
                break;
            case 5:
                precio = producto.getPrecio5();
                break;
            case 6:
                precio = producto.getPrecio6();
                break;
            case 7:
                precio = producto.getPrecio7();
        }
        return precio;
    }

    public static Float getImpuestoByLista(Producto producto, Integer lista) {
        Float impuesto = 0F;
        return impuesto;
    }
}
