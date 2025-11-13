package ar.com.gmeventas.util;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.IvaVentas;
//import ar.com.gmeventas.entities.Titular;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mario
 */
public class UtilFrame {

    private final int qr_TamAncho = 200;
    private final int qr_TamAlto = 200;
    private final String qr_formato = "png";
    private final String qr_ruta = "c:/ventas/qr/codigoQR";
    private final String qr_extension = ".png";
    private static final String qr_url = "https://www.afip.gob.ar/fe/qr/?p=";
    private static final String qr_version = "1";
    private final static SimpleDateFormat qr_sdf = new SimpleDateFormat("yyyy/MM/dd");
    private static String qr_fecha;
    private final String qr_cuit_emisor = "20339518409"; //SANTORO GASTON MATEO
    private final String qr_ptoVta = "2";
    private final String qr_tipoCmpbte = "6"; // ver estructuras
    private String qr_nroCmpbte;
    private String qr_importe;
    private final String qr_moneda = "PES";
    private final String qr_cotiz = "1";
    private String qr_tipoDocReceptor;
    private String qr_nroDocReceptor;
    private final String qr_tipoCodAutoriz = "E";
    private String qr_codigoAutoriz;

    public static String fecha(String fe) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        int largo = fe.length();
        String fe1 = fe;
        String str = sdf.format(new Date());
        if (fe.equals("")) {
            fe = sdf.format(new Date());
        } else {
            if (largo == 2) {
                fe = fe1 + str.substring(2, 10);
            } else {
                if (largo == 5) {
                    fe = fe1 + str.substring(5, 10);
                }
            }
        }
        return fe;
    }

    public static String getStringLargoNumero(String data, Integer largo) {
        String str = "";
        for (Integer i = 0; i < largo; i++) {
            str += " ";
        }
        String str3 = str + data;
        int largo0 = data.length();
        int largoT = str3.length();
        String resultado = str3.substring(largo0, largoT);
        return resultado;
    }
    
    public static String getStringLargoTexto(String data, Integer largo) {
        String resultado;
        String str = " ";
        for (int i = 0; i < largo; i++) {
            str += " ";
        }
        String str3 = data + str;
        resultado = str3.substring(0, largo);
        return resultado;
    }
    
//    public static String crearQr(Titular titular, Cliente cliente, IvaVentas iv) {
//        String data = qr_url
//               + "{\"ver\":" + qr_version;
////        99
//        qr_fecha = qr_sdf.format(iv.getFecha());
//        /*
//        
//                + ",\"fecha\":\"" + fecha_qr + "\""
//                + ",\"cuit\":" + cuit_qr
//                + ",\"ptoVta\":" + puntoVenta_qr
//                + ",\"tipoCmp\":" + tipoComprobante_qr
//                + ",\"nroCmp\":" + numeroComprobante_qr
//                + ",\"importe\":" + importe_qr
//                + ",\"moneda\":\"" + moneda_qr + "\""
//                + ",\"ctz\":" + cotiz_qr
//                + ",\"tipoDocRec\":" + tipoDoc_qr
//                + ",\"nroDocRec\":" + numeroDoc_qr
//                + ",\"tipoCodAut\":\"" + tipoCodigoAutoriz_qr + "\""
//                + ",\"codAut\":" + nroCae_qr + "}";
//        */
//        
//        /*
//        private final String qr_url = "https://www.afip.gob.ar/fe/qr/";
//    private final String qr_version = "1";
//    private final SimpleDateFormat qr_sdf = new SimpleDateFormat("yyyy/MM/dd");
//    private final String qr_cuit_emisor = "20339518409"; //SANTORO GASTON MATEO
//    private final String qr_ptoVta = "2";
//    private final String qr_tipoCmpbte = "6"; // ver estructuras
//    private String qr_nroCmpbte;
//    private String qr_importe;
//    private final String qr_moneda="PES";
//    private final String qr_cotiz="1";
//    private String qr_tipoDocReceptor;
//    private String qr_nroDocReceptor;
//    private final String qr_tipoCodAutoriz="E";
//    private String qr_codigoAutoriz;
//        */
//        return data;
//    }
    public static JTable limpiarTabla(JTable tabla) {
        int rows = tabla.getRowCount();
        if (rows > 0) {
            DefaultTableModel tbl = (DefaultTableModel) tabla.getModel();
            for (int i = 0; i < rows; i++) {
                tbl.removeRow(0);
            }
            tabla.setModel(tbl);
        }
        return tabla;
    }

    public static Integer controlDocumento(String doc, Integer tipo, Integer categoria) {
        //  ERRORES EN DOCUMENTO DNI Y CATEGORIA
        // 0 - correcto
        // 1 - cuit o cuil sin guiones
        // 3 - dni con guiones o puntos
        // 2 - inscripto o monotributo con cuil
        // 4 - dni monotributo
        // 5 - dni inscripto
        // 6 - dni exento
        // 7 - cons final 99 con doc > 1 digito
        // 8 - dni corto < 7 digitos
        // 9 - error en cuil cuit
        // 10 - inscripto o monotributo con 99 sin identificar

        // 20-14255320-2
        // 1234567890123
        // CATEGORIAS
        /*
        1 inscripto
        2 mono
        3 exento
        4 cons final
         */
        // TIPOS DOCUMENTOS
        /*
        DNI 96
        CUIT 80
        CUIL 86
        CONS FINAL SIN IDENTIFICAR 99
         */
//        System.out.println(categoria);
//        System.out.println(tipo);
//        System.out.println(doc);
//        System.exit(0);
        int largo = doc.length();
        if (categoria.equals(4)) {
            if (tipo.equals(99)) {
                if (largo > 1) {
                    JOptionPane.showMessageDialog(null, "ERROR 7 - EN DOC INGRESE 0");
                    return 7;
                } else {
                    if (largo == 1) {
                        return 0;
                    }
                }
            } else {
                if (tipo.equals(96)) {
                    int err = 0;
                    if (largo > 7) {
                        for (int i = 0; i < largo; i++) {
                            if (doc.substring(0, 0).equals(".")) {
                                JOptionPane.showMessageDialog(null, "ERROR 3 - DOC ELIMINE LOS PUNTOS");
                                err = 3;
                            } else {
                                if (doc.substring(0, 0).equals("-")) {
                                    JOptionPane.showMessageDialog(null, "ERROR 3 - DOC ELIMINE LOS GUIONES");
                                    err = 3;
                                } else {
                                    err = 0;
                                }
                            }
                        }
                        return err;
                    } else {
                        JOptionPane.showMessageDialog(null, "ERROR 8 - DOC MENOR A 7 DIGITOS");
                        return 8;
                    }
                } else {
                    if (largo == 11) {
                        JOptionPane.showMessageDialog(null, "ERROR 1 - CUIT O CUIL SIN GUIONES");
                        return 1;
                    } else {
                        if (largo == 13) {
                            return 0;
                        } else {
                            JOptionPane.showMessageDialog(null, "ERROR 9 - EN CUIT O CUIL");
                            return 9;
                        }
                    }
                }
            }
        } else {
            if (categoria.equals(1)) {
                if (largo == 11) {
                    JOptionPane.showMessageDialog(null, "ERROR 1 - CUIT SIN GUIONES");
                    return 1;
                } else {
                    if (largo == 13) {
                        if (tipo.equals(96)) {
                            JOptionPane.showMessageDialog(null, "ERROR 5 - INSCRIPTO CON DNI");
                            return 5;
                        } else {
                            if (tipo.equals(86)) {
                                JOptionPane.showMessageDialog(null, "ERROR 2 - INSCRIPTO CON CUIL");
                                return 2;
                            } else {
                                if (tipo.equals(99)) {
                                    JOptionPane.showMessageDialog(null, "ERROR 10 - INSCRIPTO SIN IDENTIFICAR");
                                    return 10;
                                } else {
                                    return 0;
                                }
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "ERROR 9 - EN CUIT O CUIL");
                        return 9;
                    }
                }
            } else {
                if (categoria.equals(2)) {
                    if (largo == 11) {
                        JOptionPane.showMessageDialog(null, "ERROR 1 - CUIT SIN GUIONES");
                        return 1;
                    } else {
                        if (largo == 13) {
                            if (tipo.equals(96)) {
                                JOptionPane.showMessageDialog(null, "ERROR 4 - MONOTRIBUTO CON DNI");
                                return 4;
                            } else {
                                if (tipo.equals(86)) {
                                    JOptionPane.showMessageDialog(null, "ERROR 2 - MONOTRIBUTO CON CUIL");
                                    return 2;
                                } else {
                                    if (tipo.equals(99)) {
                                        JOptionPane.showMessageDialog(null, "ERROR 10 - MONOTRIBUTO SIN IDENTIFICAR");
                                        return 10;
                                    } else {
                                        return 0;
                                    }
                                }
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "ERROR 9 - EN CUIT");
                            return 9;
                        }
                    }
                } else {
                    if (largo == 11) {
                        JOptionPane.showMessageDialog(null, "ERROR 1 - CUIT SIN GUIONES");
                        return 1;
                    } else {
                        if (largo == 13) {
                            if (tipo.equals(96)) {
                                JOptionPane.showMessageDialog(null, "ERROR 4 - EXENTO CON DNI");
                                return 4;
                            } else {
                                if (tipo.equals(86)) {
                                    JOptionPane.showMessageDialog(null, "ERROR 2 - EXENTO CON CUIL");
                                    return 2;
                                } else {
                                    if (tipo.equals(99)) {
                                        JOptionPane.showMessageDialog(null, "ERROR 10 - EXENTO SIN IDENTIFICAR");
                                        return 10;
                                    } else {
                                        return 0;
                                    }
                                }
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "ERROR 9 - EN CUIT");
                            return 9;
                        }
                    }
                }
            }
        }
        return 0;
    }
}
