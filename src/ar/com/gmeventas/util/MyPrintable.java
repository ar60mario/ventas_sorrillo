/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import static java.awt.print.Printable.NO_SUCH_PAGE;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Mario
 */
public class MyPrintable implements Printable{

    
    public int print(Graphics g, PageFormat pf, int pageIndex) {
        if (pageIndex != 0) {
            return NO_SUCH_PAGE;
        }
        Graphics2D g2 = (Graphics2D) g;
        String ruta1 = "c:/ventas/factura.txt";
        File archivo1 = new File(ruta1);
        BufferedReader bw2;
        String linea;
        int row = 25;
        try {
            bw2 = new BufferedReader(new FileReader(archivo1));
//            System.out.println(bw2);

        } catch (FileNotFoundException ex) {
            Logger.getLogger(MyPrintable.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        }
        try {
            while ((linea = bw2.readLine()) != null) {
//                System.out.println(linea);
                g2.setFont(new Font("Monospaced", Font.PLAIN, 8));
//                g2.setFont(new Font("OCRAEXT", Font.PLAIN, 10));
                g2.drawString(linea, 20, row);
                row += 11;
            }
        } catch (IOException ex) {
            Logger.getLogger(MyPrintable.class.getName()).log(Level.SEVERE, null, ex);
        }
        return PAGE_EXISTS;
    }
}
