package ar.com.gmeventas.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/**
 *
 * @author argia
 */
public class UtilImprime {

    public static void imprimeTxt() {
//        String ruta1 = "c:/users/public/ventas/txt_folder/factura.txt";
        String ruta1 = UtilFacturas.getRutaFacturaTxt();
        int largo = ruta1.length();
        String ruta2 = ruta1.substring(0, largo -11);
        File archivo1 = new File(ruta1);

        BufferedReader bw1 = null;
        FileReader fr = null;
        String linea="";
        try {
            // Apertura del fichero y creacion de BufferedReader para poder
            // hacer una lectura comoda (disponer del metodo readLine()).
            fr = new FileReader(archivo1);
            bw1 = new BufferedReader(fr);

            // Lectura del fichero
            
//            linea = bw1.readLine();
//            linea = bw1.readLine();
            while ((linea = bw1.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // En el finally cerramos el fichero, para asegurarnos
            // que se cierra tanto si todo va bien como si salta 
            // una excepcion.
            try {
                if (null != fr) {
                    fr.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String ruta = ruta2 + "impre.bat";
//        String ruta = "c:/users/public/ventas/txt_folder/impre.bat";
        System.out.println(ruta);
        try {
            Runtime.getRuntime().exec(ruta);
            System.out.println("aqui si");
        } catch (Exception ioe) {
            System.out.println(ioe);
        }
    }
    
    
}
