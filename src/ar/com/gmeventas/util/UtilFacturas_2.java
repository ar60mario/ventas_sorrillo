package ar.com.gmeventas.util;

import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.IvaVentas;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import ar.com.gmeventas.entities.RenglonFactura;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.RenglonComprobanteVentaService;
import ar.com.gmeventas.services.RenglonFacturaService;
import com.sun.glass.ui.Application;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.input.KeyCode;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import jdk.nashorn.internal.runtime.regexp.joni.encoding.CharacterType;

/**
 *
 * @author Mario
 */
public class UtilFacturas_2 {

    private final static DecimalFormat df = new DecimalFormat("#0.00");
//    private static final List<Condicion> condiciones = new ArrayList<>();
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private static final DecimalFormat dfC = new DecimalFormat("#0.0");
    private static final DecimalFormat dfI = new DecimalFormat("#0");
    private static DecimalFormat dfN = new DecimalFormat("00000000");
    private static DecimalFormat dfS = new DecimalFormat("0000");

//    public ClasePreFactura calcularTotales() {
//        ClasePreFactura cpf = new ClasePreFactura();
//        cpf.setCantidadProductos(5);
//        return cpf;
//    }
    public static void generaTxt(IvaVentas co) {

        Integer cVta = co.getCliente().getFormaDePago();
        String condicion = "CONTADO";
        switch (cVta) {
            case 1:
                condicion = "CONTADO";
                break;
            case 2:
                condicion = "7 dias Fecha Factura";
                break;
            case 3:
                condicion = "14 dias Fecha Factura";
                break;
            case 4:
                condicion = "OTRO";
                break;
            default:
                condicion = "CONTADO";
        }

        String tx1;
        String tx2;
        String txt1;
        String txt2;
//        if (co.get Row1() != null) {
//            tx1 = co.getRow1();
//        } else {
//            tx1 = "";
//        }
//        if (co.getRow2() != null) {
//            tx2 = co.getRow2();
//        } else {
//            tx2 = "";
//        }
//        txt1 = UtilFrame.getStringLargoTexto(tx1, 82);
//        txt2 = UtilFrame.getStringLargoTexto(tx2, 82);
        String ruta1 = "c:/ventas/txt_folder/factura.txt";
        List<RenglonFactura> renglones;
        try {
            renglones = new RenglonFacturaService().getAllRenglonFacturaFromIvaVentas(co);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 275");
            return;
        }
        File archivo1 = new File(ruta1);
        String codigoCliente = co.getCliente().getCodigo();
        String nombreCliente = co.getCliente().getRazonSocial();
//        int fp = co.getCliente().getFormaDePago();
        Configuracion cfg = null;
        Integer nro;
        nro = co.getNumeroFactura();
        String letra = co.getLetra();
        try {
            cfg = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            return;
        }
        if (letra.equals("A")) {
            cfg.setNumeroFacturaA(nro);
        } else {
            cfg.setNumeroFacturaB(nro);
        }
        Integer sucu = cfg.getSucursalA();

        String codigo = UtilFrame.getStringLargoNumero(codigoCliente, 8);
        String items = String.valueOf(renglones.size());
        String its = UtilFrame.getStringLargoNumero(items, 3);
        String nmbr = UtilFrame.getStringLargoTexto(co.getCliente().getRazonSocial(), 81);
//        String tipo = "  VARIOS  ";
//        if (co.getTipo() != null) {
//            if (tipo.equals(2)) {
//                tipo = "DEVOLUCION";
//            }
//        }
        try {
            BufferedWriter bw1 = new BufferedWriter(new FileWriter(archivo1));
            //0123456789012345678901234567890123456789012345678901234567890123456789012345678901234567
            bw1.write("ID: " + dfS.format(sucu) + "-" + dfN.format(nro) + " Cte: " + codigo + " " + nombreCliente + "\n");
            bw1.write("----------------------------------------------------------------\n");
            bw1.write("Valorizacion X Documento no valido como factura           " + sdf.format(co.getFecha()) + "\n");
            bw1.write("----------------------------------------------------------------\n");
            bw1.write("CANT   DESCRIPCION   P.UNIT DTO IMPORTE SUG.\n");
            bw1.write("----------------------------------------------------------------\n");

//            bw1.write("|                                       | Cuit. numero. |  CONDICION    |   CLIENTE:   |\n");
//            bw1.write("|                                       |               |   " + condicion + "     | " + codigo + "    |\n");
//            bw1.write("|  " + tipo + "                           |----------------------------------------------|\n");
//            bw1.write("|                                    |   FECHA    |  Nro. REMITO  |     items       |\n");
//            bw1.write("|                                    | " + sdf.format(co.getFecha()) + " |    " + dfN.format(co.getNumero()) + "   |      " + its + "       |\n");
//            bw1.write("|  " + nmbr + "|\n");
//            bw1.write("-------------------------------------------------------------------------------------\n");
//            bw1.write("|  | CANT | DETALLE                                        |   PRECIO   |   TOTAL   |\n");
//            bw1.write("-------------------------------------------------------------------------------------\n");
            Integer lin = 0;
            for (RenglonFactura rv : renglones) {
                lin += 1;
                Float can = rv.getCantidad();
//                Double pre = rv.getTotal();
//                if (can == 0) {
                Double pre = (rv.getGravado() + rv.getImpuesto() + rv.getIva()) / rv.getCantidad();
//                } else {
//                    pre = pre / can;
//                }
                String str2 = lin.toString();
                String str00 = UtilFrame.getStringLargoNumero(str2, 3);
                str2 = dfI.format(rv.getCantidad());
                String str01 = UtilFrame.getStringLargoNumero(str2, 4);
                str2 = rv.getDescripcion();
                String str02 = UtilFrame.getStringLargoTexto(str2, 34);
                str2 = df.format(pre);
                String str03 = UtilFrame.getStringLargoNumero(str2, 10);
                str2 = df.format(rv.getTotal());
                String str04 = UtilFrame.getStringLargoNumero(str2, 10);

                bw1.write(" ");
                bw1.write(str01 + "  ");
                bw1.write(str02 + " ");
                bw1.write(str03 + " ");
                bw1.write(str04 + "\n");
//                System.out.print(str00);
//                System.out.print(" ");
//                System.out.print(str01);
//                System.out.print(" ");
//                System.out.print(str02);
//                System.out.print(" ");
//                System.out.print(str03);
//                System.out.print(" ");
//                System.out.println(str04);
            }
//            System.exit(0);
//            int x_lin = 55 - lin;
//            if (lin < 55) {
////                for (int y = 0; y < x_lin; y++) {
////                    bw1.write("\n");
////                }
//            }
//            Date fechaV = new Date();
            String str20 = sdf.format(co.getFecha());
//            if (co.getTipo() != null) {
//                if (tipo.equals(2)) {
//                    str20 = "          ";
//                }
//            }
            String str30 = UtilFrame.getStringLargoNumero(df.format(co.getTotal()), 11);
            bw1.write("----------------------------------------------------------------\n");
            bw1.write("                                          Total Pesos \n");
            bw1.write("                                       " + str30 + "    \n");
            bw1.write("----------------------------------------------------------------\n");
//            bw1.write("| " + txt1 + "|\n");
//            bw1.write("| " + txt2 + "|\n"); //82
//            bw1.write("-------------------------------------------------------------------------------------\n");
//            bw1.write((char)27+(char)12);
            bw1.close();
        } catch (IOException ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            String cmd = "c:/ventas/copy.bat";
            Runtime.getRuntime().exec(cmd);
        } catch (Exception ioe) {
            System.out.println(ioe);
        }
    }

    public static void generaTicketB(IvaVentas co) {

        Integer cVta = co.getCliente().getFormaDePago();
        String condicion = "CONTADO";
        switch (cVta) {
            case 1:
                condicion = "CONTADO";
                break;
            case 2:
                condicion = "7 dias Fecha Factura";
                break;
            case 3:
                condicion = "14 dias Fecha Factura";
                break;
            case 4:
                condicion = "OTRO";
                break;
            default:
                condicion = "CONTADO";
        }

        String tx1 = co.getCae().toString();
        String tx2 = sdf.format(co.getFechaCae());
//        String txt1;
//        String txt2;
//        if (co.get Row1() != null) {
//            tx1 = co.getRow1();
//        } else {
//            tx1 = "";
//        }
//        if (co.getRow2() != null) {
//            tx2 = co.getRow2();
//        } else {
//            tx2 = "";
//        }
//        txt1 = UtilFrame.getStringLargoTexto(tx1, 82);
//        txt2 = UtilFrame.getStringLargoTexto(tx2, 82);
        String ruta1 = "c:/ventas/txt_folder/factura.txt";
        List<RenglonFactura> renglones;
        try {
            renglones = new RenglonFacturaService().getAllRenglonFacturaFromIvaVentas(co);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 275");
            return;
        }
        File archivo1 = new File(ruta1);
        String codigoCliente = co.getCliente().getCodigo();
        String nombreCliente = co.getCliente().getRazonSocial();
//        int fp = co.getCliente().getFormaDePago();
        Configuracion cfg = null;
        Integer nro;
        nro = co.getNumeroFactura();
        String letra = co.getLetra();
//        try {
//            cfg = new ConfiguracionService().getFacturas(1L);
//        } catch (Exception ex) {
//            Logger.getLogger(UtilFacturas.class.getName()).log(Level.SEVERE, null, ex);
//            return;
//        }
//        if (letra.equals("A")) {
//            cfg.setNumeroFacturaA(nro);
//        } else {
//            cfg.setNumeroFacturaB(nro);
//        }
        Integer sucu = co.getNumeroSucursal();

        String codigo = UtilFrame.getStringLargoNumero(codigoCliente, 8);
        String items = String.valueOf(renglones.size());
        String its = UtilFrame.getStringLargoNumero(items, 3);
        String nmbr = UtilFrame.getStringLargoTexto(co.getCliente().getRazonSocial(), 81);
//        String tipo = "  VARIOS  ";
//        if (co.getTipo() != null) {
//            if (tipo.equals(2)) {
//                tipo = "DEVOLUCION";
//            }
//        }
        try {
            BufferedWriter bw1 = new BufferedWriter(new FileWriter(archivo1));
            //0123456789012345678901234567890123456789012345678901234567890123456789012345678901234567
            bw1.write(" \n");
            bw1.write("ID: " + dfS.format(sucu) + "-" + dfN.format(nro) + " Cte: " + codigo + " " + nombreCliente + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("FACTURA B                                                " + sdf.format(co.getFecha()) + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("CANT   DESCRIPCION                                P.UNIT    IMPORTE\n");
            bw1.write("-------------------------------------------------------------------\n");

            Integer lin = 0;
            for (RenglonFactura rv : renglones) {
                lin += 1;
                Float can = rv.getCantidad();
//                Double pre = rv.getTotal();
//                if (can == 0) {
                Double pre = (rv.getGravado() + rv.getImpuesto() + rv.getIva()) / rv.getCantidad();
//                } else {
//                    pre = pre / can;
//                }
                String str2 = lin.toString();
//                String str00 = UtilFrame.getStringLargoNumero(str2, 3);
                str2 = dfI.format(rv.getCantidad());
                String str01 = UtilFrame.getStringLargoNumero(str2, 4);
                str2 = rv.getDescripcion();
                String str02 = UtilFrame.getStringLargoTexto(str2, 35);
                str2 = df.format(pre);
                String str03 = UtilFrame.getStringLargoNumero(str2, 10);
                str2 = df.format(rv.getTotal());
                String str04 = UtilFrame.getStringLargoNumero(str2, 10);

//                bw1.write(" ");
                bw1.write(str01 + "  ");
                bw1.write(str02 + " ");
                bw1.write(str03 + " ");
                bw1.write(str04 + "\n");

            }

            tx2 = sdf.format(co.getFechaCae());
//            if (co.getTipo() != null) {
//                if (tipo.equals(2)) {
//                    str20 = "          ";
//                }
//            }
            String str30 = UtilFrame.getStringLargoNumero(df.format(co.getTotal()), 11);
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("                                                        Total Pesos \n");
            bw1.write("                                                       " + str30 + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("   CAE Nro.:       " + tx1 + "\n");
            bw1.write("   FECHA VTO. CAE: " + tx2 + "\n"); //82
            bw1.write("-------------------------------------------------------------------\n");
            for (int w = 0; w < 19; w++) {
                bw1.write(" \n");
            }
            bw1.close();
        } catch (IOException ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
        }

//        try {
//            String cmd = "c:/ventas/copy.bat";
//            Runtime.getRuntime().exec(cmd);
//        } catch (Exception ioe) {
//            System.out.println(ioe);
//        }

//        try {
//            String cmd = "c:/ventas/copy.bat";
//            Runtime.getRuntime().exec(cmd);
//        } catch (Exception ioe) {
//            System.out.println(ioe);
//        }
    }

    public static void generaTicketX(ComprobanteVenta co) {

//        Integer cVta = co.getCliente().getFormaDePago();
//        String condicion = "CONTADO";
//        switch (cVta) {
//            case 1:
//                condicion = "CONTADO";
//                break;
//            case 2:
//                condicion = "7 dias Fecha Factura";
//                break;
//            case 3:
//                condicion = "14 dias Fecha Factura";
//                break;
//            case 4:
//                condicion = "OTRO";
//                break;
//            default:
//                condicion = "CONTADO";
//        }
//        String tx1 = co.getCae().toString();
//        String tx2 = sdf.format(co.getFechaCae());
//        String txt1;
//        String txt2;
//        if (co.get Row1() != null) {
//            tx1 = co.getRow1();
//        } else {
//            tx1 = "";
//        }
//        if (co.getRow2() != null) {
//            tx2 = co.getRow2();
//        } else {
//            tx2 = "";
//        }
//        txt1 = UtilFrame.getStringLargoTexto(tx1, 82);
//        txt2 = UtilFrame.getStringLargoTexto(tx2, 82);
//        String ruta1 = "c:/users/public/ventas/txt_folder/factura.txt";
        String ruta1 = getRutaFacturaTxt();
        List<RenglonComprobanteVenta> renglones;
        try {
            renglones = new RenglonComprobanteVentaService().getAllRenglonFacturaFromIvaVentas(co);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 275");
            return;
        }
        File archivo1 = new File(ruta1);
        String codigoCliente = co.getCliente().getCodigo();
        String nombreCliente = co.getCliente().getRazonSocial();
//        int fp = co.getCliente().getFormaDePago();
        Configuracion cfg = null;
        Integer nro;
        nro = co.getNumeroFactura();
//        String letra = co.getLetra();
//        try {
//            cfg = new ConfiguracionService().getFacturas(1L);
//        } catch (Exception ex) {
//            Logger.getLogger(UtilFacturas.class.getName()).log(Level.SEVERE, null, ex);
//            return;
//        }
//        if (letra.equals("A")) {
//            cfg.setNumeroFacturaA(nro);
//        } else {
//            cfg.setNumeroFacturaB(nro);
//        }
        Integer sucu = co.getNumeroSucursal();

        String codigo = UtilFrame.getStringLargoNumero(codigoCliente, 8);
//        String items = String.valueOf(renglones.size());
//        String its = UtilFrame.getStringLargoNumero(items, 3);
//        String nmbr = UtilFrame.getStringLargoTexto(co.getCliente().getRazonSocial(), 81);
//        String tipo = "  VARIOS  ";
//        if (co.getTipo() != null) {
//            if (tipo.equals(2)) {
//                tipo = "DEVOLUCION";
//            }
//        }
        try {
            BufferedWriter bw1 = new BufferedWriter(new FileWriter(archivo1));
            //0123456789012345678901234567890123456789012...345678901234567890123456789012345678901234567
            bw1.write(0x1B);
            bw1.write(0x0F);
            bw1.write(" \n");
            bw1.write("ID: " + dfS.format(sucu) + "-" + dfN.format(nro) + "\nCliente:" + codigo + " " + nombreCliente + "\n");
            bw1.write("-----------------------------------------------------------------\n");
//            bw1.write("FACTURA B                                                " + sdf.format(co.getFecha()) + "\n");
            bw1.write("PRESUPUESTO X                                          " + sdf.format(co.getFecha()) + "\n");
            bw1.write("-----------------------------------------------------------------\n");
            bw1.write("CANT DESCRIP                                     P.UN        IMPT\n");
            bw1.write("-----------------------------------------------------------------\n");
//----------------------
//12345678901234567890 22
            Integer lin = 0;
            for (RenglonComprobanteVenta rv : renglones) {
                lin += 1;
//                Float can = rv.getCantidad();
//                Double pre = rv.getTotal();
//                if (can == 0) {
                Double pre = rv.getGravado();
//                } else {
//                    pre = pre / can;
//                }
                String str2;// = lin.toString();
//                String str00 = UtilFrame.getStringLargoNumero(str2, 3);
                str2 = dfI.format(rv.getCantidad());
                String str01 = UtilFrame.getStringLargoNumero(str2, 4);
                // bw1.write("-------------------------------------------\n");
                //1234 56789012345678901234567890123456789012
                //     1234567890123456789 3456789012 3456789012
                //                            12345678
                //                                     1234567890
                str2 = rv.getDescripcion();
                String str02 = UtilFrame.getStringLargoTexto(str2, 37);
                str2 = df.format(pre);
                String str03 = UtilFrame.getStringLargoNumero(str2, 10);
                str2 = df.format(rv.getTotal());
                String str04 = UtilFrame.getStringLargoNumero(str2, 11);

//                bw1.write(" ");
                bw1.write(str01 + " ");
                bw1.write(str02 + " ");
                bw1.write(str03 + " ");
                bw1.write(str04 + "\n");

            }

//            tx2 = sdf.format(co.getFechaCae());
//            if (co.getTipo() != null) {
//                if (tipo.equals(2)) {
//                    str20 = "          ";
//                }
//            }
            String str40 = "";
            String str30 = UtilFrame.getStringLargoNumero(df.format(co.getTotal()), 11);
            if (co.getDescuentoGlobal() > 0.00) {
                str40 = UtilFrame.getStringLargoNumero(df.format(co.getDescuentoGlobal()), 11);
                bw1.write("-----------------------------------------------------------------\n");
                bw1.write("                                                        Descuento\n");
                bw1.write("                                                      " + str40 + "\n");
            }
            bw1.write("-----------------------------------------------------------------\n");
//            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("                                                      Total Pesos\n");
            bw1.write("                                                      " + str30 + "\n");
//            bw1.write("-------------------------------------------------------------------\n");
            //12345678901
            bw1.write("-----------------------------------------------------------------\n");
//            bw1.write("   CAE Nro.:       " + tx1 + "\n");
//            bw1.write("   FECHA VTO. CAE: " + tx2 + "\n"); //82
//            bw1.write("-------------------------------------------------------------------\n");
            for (int w = 0; w < 19; w++) {
                bw1.write(" \n");
            }
            bw1.close();
        } catch (IOException ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
        }

//        try {
//            String cmd = "c:/ventas/copy.bat";
//            Runtime.getRuntime().exec(cmd);
//        } catch (Exception ioe) {
//            System.out.println(ioe);
//        }

//        try {
//            String cmd = "c:/ventas/copy.bat";
//            Runtime.getRuntime().exec(cmd);
//        } catch (Exception ioe) {
//            System.out.println(ioe);
//        }
    }

    public static void generaTicketA(IvaVentas co) {

        Integer cVta = co.getCliente().getFormaDePago();
        String condicion = "CONTADO";
        switch (cVta) {
            case 1:
                condicion = "CONTADO";
                break;
            case 2:
                condicion = "7 dias Fecha Factura";
                break;
            case 3:
                condicion = "14 dias Fecha Factura";
                break;
            case 4:
                condicion = "OTRO";
                break;
            default:
                condicion = "CONTADO";
        }

        String tx1;
        String tx2;
        String txt1;
        String txt2;
//        if (co.get Row1() != null) {
//            tx1 = co.getRow1();
//        } else {
//            tx1 = "";
//        }
//        if (co.getRow2() != null) {
//            tx2 = co.getRow2();
//        } else {
//            tx2 = "";
//        }
//        txt1 = UtilFrame.getStringLargoTexto(tx1, 82);
//        txt2 = UtilFrame.getStringLargoTexto(tx2, 82);
        String ruta1 = "c:/ventas/txt_folder/factura.txt";
        List<RenglonFactura> renglones;
        try {
            renglones = new RenglonFacturaService().getAllRenglonFacturaFromIvaVentas(co);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 275");
            return;
        }
        File archivo1 = new File(ruta1);
        String codigoCliente = co.getCliente().getCodigo();
        String nombreCliente = co.getCliente().getRazonSocial();
//        int fp = co.getCliente().getFormaDePago();
        Configuracion cfg = null;
        Integer nro;
        nro = co.getNumeroFactura();
        String letra = co.getLetra();
        try {
            cfg = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
            return;
        }
        if (letra.equals("A")) {
            cfg.setNumeroFacturaA(nro);
        } else {
            cfg.setNumeroFacturaB(nro);
        }
        Integer sucu = cfg.getSucursalA();

        String codigo = UtilFrame.getStringLargoNumero(codigoCliente, 8);
        String items = String.valueOf(renglones.size());
        String its = UtilFrame.getStringLargoNumero(items, 3);
        String nmbr = UtilFrame.getStringLargoTexto(co.getCliente().getRazonSocial(), 81);
//        String tipo = "  VARIOS  ";
//        if (co.getTipo() != null) {
//            if (tipo.equals(2)) {
//                tipo = "DEVOLUCION";
//            }
//        }
        try {
            BufferedWriter bw1 = new BufferedWriter(new FileWriter(archivo1));
            //0123456789012345678901234567890123456789012345678901234567890123456789012345678901234567
            bw1.write(" \n");
            bw1.write("ID: " + dfS.format(sucu) + "-" + dfN.format(nro) + " Cte: " + codigo + " " + nombreCliente + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("FACTURA A                                                " + sdf.format(co.getFecha()) + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("CANT   DESCRIPCION                                 P.UNIT   IMPORTE\n");
            bw1.write("-------------------------------------------------------------------\n");
            Integer lin = 0;
            for (RenglonFactura rv : renglones) {
                lin += 1;
                Double pre = (rv.getGravado() + rv.getImpuesto() + rv.getIva()) / rv.getCantidad();
                String str2 = lin.toString();
//                String str00 = UtilFrame.getStringLargoNumero(str2, 3);
                str2 = dfI.format(rv.getCantidad());
                String str01 = UtilFrame.getStringLargoNumero(str2, 4);
                str2 = rv.getDescripcion();
                String str02 = UtilFrame.getStringLargoTexto(str2, 35);
                str2 = df.format(pre);
                String str03 = UtilFrame.getStringLargoNumero(str2, 10);
                str2 = df.format(rv.getTotal());
                String str04 = UtilFrame.getStringLargoNumero(str2, 10);

//                bw1.write(" ");
                bw1.write(str01 + " ");
                bw1.write(str02 + " ");
                bw1.write(str03 + " ");
                bw1.write(str04 + "\n");

            }
            String str2 = df.format(co.getGravado());
            String str05 = UtilFrame.getStringLargoNumero(str2, 10);
            String str20 = sdf.format(co.getFechaCae());
            tx1 = co.getCae().toString();
            str2 = df.format(co.getImpuesto());
            String str06 = UtilFrame.getStringLargoNumero(str2, 10);
            str2 = df.format(co.getIva());
            String str07 = UtilFrame.getStringLargoNumero(str2, 10);

            String str30 = UtilFrame.getStringLargoNumero(df.format(co.getTotal()), 11);
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("                                                Gravado:" + str05 + "\n");
            bw1.write("                                               Impuesto:" + str06 + "\n");
            bw1.write("                                                    Iva:" + str07 + "\n");
            bw1.write("                                                 Total: " + str30 + "\n");
            bw1.write("-------------------------------------------------------------------\n");
            bw1.write("   CAE Nro.:       " + tx1 + "\n");
            bw1.write("   FECHA VTO. CAE: " + str20 + "\n"); //82
            bw1.write("-------------------------------------------------------------------\n");

            for (int w = 0; w < 19; w++) {
                bw1.write(" \n");
            }

            bw1.close();
        } catch (IOException ex) {
            Logger.getLogger(UtilFacturas_2.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            String cmd = "c:/ventas/txt_folder/impre.bat";
            Runtime.getRuntime().exec(cmd);
        } catch (Exception ioe) {
            System.out.println(ioe);
        }
    }

//    public static void genera2Txt(Comprobante co) {
//
//        for (Condicion c : Condicion.values()) {
//            condiciones.add(c);
//        }
//        String ruta1 = "c:/ventas/factura.txt";
//        List<RenglonVenta> renglones;
//        try {
//            renglones = new RenglonVentaService().getAllRenglonesByComprobante(co);
//        } catch (Exception ex) {
//            Logger.getLogger(VerComprobantesByFechaFrame.class.getName()).log(Level.SEVERE, null, ex);
//            JOptionPane.showMessageDialog(null, "ERROR 275");
//            return;
//        }
//        File archivo1 = new File(ruta1);
//        String codigoCliente = co.getCliente().getCodigo();
//        int fp = co.getCliente().getFormaDePago();
//        String condicion = condiciones.get(fp).getNombre();
//        String codigo = UtilFrame.getStringLargoNumero(codigoCliente, 8);
//        String items = String.valueOf(renglones.size());
//        String its = UtilFrame.getStringLargoNumero(items, 3);
//        String nmbr = UtilFrame.getStringLargoTexto(co.getCliente().getRazonSocial(), 81);
//        try {
//            BufferedWriter bw1 = new BufferedWriter(new FileWriter(archivo1));
//            bw1.write("\n \n \n \n");
//            bw1.write("          La falta de pago a su vencimiento dara origen a intereses punitorios\n");
//            //0123456789012345678901234567890123456789012345678901234567890123456789012345678901234567
//            bw1.write("----------------------------------------------------------------------------------------\n");
//            bw1.write("|                                       | Cuit. numero. |  CONDICION    |   CLIENTE:   |\n");
//            bw1.write("|                                       |               |   " + condicion + "     | " + codigo + "    |\n");
//            bw1.write("|  VARIOS                               |----------------------------------------------|\n");
//            bw1.write("|                                       |   FECHA    |  Nro. REMITO  |     items       |\n");
//            bw1.write("|                                       | " + sdf.format(co.getFecha()) + " |    " + dfN.format(co.getNumero()) + "   |      " + its + "       |\n");
//            bw1.write("|  " + nmbr + "   |\n");
//            bw1.write("----------------------------------------------------------------------------------------\n");
//            bw1.write("| ITM | CANT | DETALLE                                        |   PRECIO   |   TOTAL   |\n");
//            bw1.write("----------------------------------------------------------------------------------------\n");
//            Integer lin = 0;
//            Integer lin2 = 0;
//            for (RenglonVenta rv : renglones) {
//
//                lin2 += 1;
//                if (lin2 < 60) {
//                    continue;
//                }
//                lin += 1;
//                Float can = rv.getCantidad();
//                Double pre = rv.getTotal();
//                pre = pre / can;
//                String str2 = lin.toString();
//                String str00 = UtilFrame.getStringLargoNumero(str2, 3);
//                str2 = dfI.format(rv.getCantidad());
//                String str01 = UtilFrame.getStringLargoNumero(str2, 6);
//                str2 = rv.getDescripcion();
//                String str02 = UtilFrame.getStringLargoTexto(str2, 48);
//                str2 = df.format(pre);
//                String str03 = UtilFrame.getStringLargoNumero(str2, 10);
//                str2 = df.format(rv.getTotal());
//                String str04 = UtilFrame.getStringLargoNumero(str2, 10);
//
//                bw1.write(str00 + " ");
//                bw1.write(str01 + "  ");
//                bw1.write(str02 + " ");
//                bw1.write(str03 + " ");
//                bw1.write(str04 + "\n");
////                System.out.print(str00);
////                System.out.print(" ");
////                System.out.print(str01);
////                System.out.print(" ");
////                System.out.print(str02);
////                System.out.print(" ");
////                System.out.print(str03);
////                System.out.print(" ");
////                System.out.println(str04);
//            }
////            System.exit(0);
//            int x_lin = 42 - lin;
//            if (lin < 42) {
//                for (int y = 0; y < x_lin; y++) {
//                    bw1.write("\n");
//                }
//            }
//            Date fechaV = new Date();
//            String str20 = sdf.format(fechaV);
//            String str30 = UtilFrame.getStringLargoNumero(df.format(co.getTotal()), 11);
//            bw1.write("----------------------------------------------------------------------------------------\n");
//            bw1.write("|                                               Vencimiento             Total Pesos    |\n");
//            bw1.write("|                                               " + str20 + "             " + str30 + "    |\n");
//            bw1.write("----------------------------------------------------------------------------------------\n");
//            bw1.close();
//        } catch (IOException ex) {
//            Logger.getLogger(VerComprobantesByFechaFrame.class.getName()).log(Level.SEVERE, null, ex);
//        }
//
//        try {
//            String cmd = "c:/ventas/copy.bat";
//            Runtime.getRuntime().exec(cmd);
//        } catch (Exception ioe) {
//            System.out.println(ioe);
//        }
//    }
    public static Double calcularLinea(Double precio, Double descuento, Integer cantidad) {
        Double cuenta;
        BigDecimal prec0 = new BigDecimal(df.format(precio).replace(",", "."));
        BigDecimal desc0 = new BigDecimal(df.format(descuento).replace(",", "."));
        BigDecimal cant0 = new BigDecimal(df.format(cantidad).replace(",", "."));
        BigDecimal total0 = prec0.subtract(desc0);
        total0 = total0.multiply(cant0);
        cuenta = Double.valueOf(total0.toString());
        return cuenta;
//        if (descuento.equals(0)) {
//            Double cuenta0 = precio * cantidad;
//            String cuenta1 = df.format(cuenta0);
//            Double cuenta2 = Double.valueOf(cuenta1.replaceAll(",","."));
//            return cuenta2;
//        } else {
//            Double descuento0 = precio * descuento / 100;
//            Double precio0 = precio - descuento0;
//            Double cuenta0 = precio0 * cantidad;
//            String cuenta1 = df.format(cuenta0);
//            Double cuenta2 = Double.valueOf(cuenta1.replace(",", "."));
//            return cuenta2;
//        }
    }

    public static RenglonComprobanteVenta calcularLineaNuevoPrecioCF(RenglonComprobanteVenta rf, Double nuevoPrecio) {
//        RenglonComprobanteVenta cuenta=new RenglonComprobanteVenta();
        BigDecimal prec0 = new BigDecimal(df.format(nuevoPrecio).replace(",", "."));
        BigDecimal cant0 = new BigDecimal(df.format(rf.getCantidad()).replace(",", "."));
        BigDecimal total0 = prec0.multiply(cant0);
        rf.setDescuento(0.0);
        rf.setGravado(nuevoPrecio);
        rf.setIva(0.0);
        rf.setTotal(total0.doubleValue());
        return rf;

    }

    public static RenglonComprobanteVenta calcularLineaNuevCantidadCF(RenglonComprobanteVenta rf, Float nuevaCantidad) {
        RenglonComprobanteVenta rcv = new RenglonComprobanteVenta();
        BigDecimal cant0 = new BigDecimal(df.format(nuevaCantidad).replace(",", "."));
        BigDecimal prec0 = new BigDecimal(df.format(rf.getGravado()).replace(",", "."));
        BigDecimal total0 = prec0.multiply(cant0);
        rcv.setDescuento(0.0);
        rcv.setCantidad(cant0.floatValue());
        rcv.setImpuesto(0.0);
        rcv.setIva(0.0);
        rcv.setTotal(total0.doubleValue());
        return rcv;

    }

    public static Double getDescuentoLinea(Float descuento, Double precio) {
        Double desc;
//        System.out.println(precio);
//        System.exit(0);
//        System.out.println(descuento);
//        System.out.println(precio);
        BigDecimal desc0 = new BigDecimal(df.format(descuento).replace(",", "."));
        BigDecimal cien = new BigDecimal("100");
        BigDecimal prec0 = new BigDecimal(df.format(precio).replace(",", "."));
        BigDecimal descu = prec0.multiply(desc0);
        descu = descu.divide(cien, RoundingMode.UP);
//        System.out.println(desc0);
//        System.out.println(descu);
//        System.out.println(cien);
        cien = descu.add(new BigDecimal("0.005"));
        cien = cien.setScale(2, RoundingMode.DOWN);
        desc = cien.doubleValue();
//        System.out.println(cien);
//        System.exit(0);
        return desc;
    }

    public static Integer getCantidadItems(JTable tabla) {
        int rows = tabla.getRowCount();
        return rows;
    }

    public static Double getDescuentoTotalLinea(Double desc, Integer cant) {
        Double descu;
        BigDecimal desc0 = new BigDecimal(df.format(desc).replace(",", "."));
        BigDecimal cant0 = new BigDecimal(cant.toString());
        BigDecimal descue = desc0.multiply(cant0);
        descu = descue.doubleValue();
        return descu;
    }

    public static String getRutaFacturaTxt() {
        String ruta;
        Integer opc = 0;
        String rutaConfig = "c:/ventas/txt_folder/parametrosPrn.txt";
        FileReader fr1 = null;
        try {
            fr1 = new FileReader(rutaConfig);
        } catch (FileNotFoundException ex) {
            opc = 1;
            JOptionPane.showMessageDialog(null, "UBICACION NO DEFINIDA");
            return null;
        }
        String rutaPrn1 = "";
        String rutaPrn2 = "";
        String rutaPrn3 = "";

        BufferedReader br = new BufferedReader(fr1);
        try {
            rutaPrn1 = br.readLine();
            rutaPrn2 = br.readLine();
        } catch (IOException ex) {
//            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 877 - RUTA IMPRESORA");
            return null;
        }
        try {
            fr1.close();
        } catch (IOException ex) {
//            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "ERROR 226 - PARAMETROS");
            return null;
        }
        ruta = rutaPrn2 + "factura.txt";

        return ruta;
    }
}
