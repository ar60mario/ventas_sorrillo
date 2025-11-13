package ar.com.gmeventas.util;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.EstadoAfip;
import ar.com.gmeventas.entities.Factura;
import ar.com.gmeventas.entities.IvaVentas;
import ar.com.gmeventas.entities.TicketTime;
import ar.com.gmeventas.entities.TitularCuit;
import ar.com.gmeventas.frame.FacturarFrame;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.IvaVentasService;
import ar.com.gmeventas.services.TicketTimeService;
import com.jacob.activeX.ActiveXComponent;
import com.jacob.com.Dispatch;
import com.jacob.com.LibraryLoader;
import com.jacob.com.Variant;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import static java.lang.Math.rint;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class UtilAfip {

    private static DecimalFormat df = new DecimalFormat("#0.00");
    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private static String wsdl = "https://wsaa.afip.gov.ar/ws/services/LoginCms"; //24249114800 Daniela
    private static ActiveXComponent wsaa;
    private static String folder = "c:/ventasDaniela/comprobantes/";
    private static String folderCrt = "c:/ventasDaniela/crt/";
    private static String letra = "C";

    public static Integer getUltimaFacturaEnAfip(TitularCuit titular) throws Exception {
        Integer ultimo = 0;
        String cui = titular.getCuit();
        String cuit = cui.substring(0, 2) + cui.substring(3, 11) + cui.substring(12, 13);
        try {
            LibraryLoader.loadJacobLibrary();
            Dispatch.call(wsaa, "Autenticar",
                    new Variant("wsfe"),
                    new Variant(folderCrt + titular.getCrt()),
                    new Variant(folderCrt + titular.getKey()),
                    new Variant(wsdl));
            String excepcion = Dispatch.get(wsaa, "Excepcion").toString();
            String token = Dispatch.get(wsaa, "Token").toString();
            String sign = Dispatch.get(wsaa, "Sign").toString();
            ActiveXComponent wsfev1 = new ActiveXComponent("WSFEv1");
            Dispatch.put(wsfev1, "Cuit", new Variant(cuit));
            Dispatch.put(wsfev1, "Token", new Variant(token));
            Dispatch.put(wsfev1, "Sign", new Variant(sign));
            String cache = "";
            wsdl = "https://servicios1.afip.gov.ar/wsfev1/service.asmx?WSDL";
            Dispatch.call(wsfev1, "Conectar",
                    new Variant(cache),
                    new Variant(wsdl)
            );
            String tipo_cbte = "1";
            tipo_cbte = "11"; //Factura C
            String pto_vta = "5"; // Sucursal declarada WS
            Variant ult = Dispatch.call(wsfev1, "CompUltimoAutorizado",
                    new Variant(tipo_cbte),
                    new Variant(pto_vta));
            excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
            String ultimoNro = ult.toString();
            ultimo = Integer.valueOf(ultimoNro);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "ERROR Nro. 50 - CONEXION ARCA");
            System.exit(0);
        }
        return ultimo;
    }

    public static EstadoAfip enviarFacturaMonotributo(Cliente cliente, TitularCuit titular,
            Factura factura) throws Exception {
        EstadoAfip e = new EstadoAfip();
        String cui = titular.getCuit();
        String cuiCli = cliente.getCuit();
        String cuitCli;
        String cuit = cui.substring(0, 2) + cui.substring(3, 11) + cui.substring(12, 13);
        if (cuiCli.equals("0")) {
            cuitCli = "00000000000";
        } else {
            cuitCli = cuiCli.substring(0, 2) + cuiCli.substring(3, 11) + cuiCli.substring(12, 13);
        }
//        System.out.println(factura.getGravado());
//        System.out.println(factura.getImpuesto());
//        System.out.println(factura.getIva());
//        System.out.println(factura.getTotal());
//        System.exit(0);
        String tipoD = String.valueOf(cliente.getTipo());
        String pto_vta = titular.getPutoVenta().toString();
        TicketTime tkt = null;
        String crt = folderCrt + titular.getCrt();
        String key = folderCrt + titular.getKey();
        Calendar cal = Calendar.getInstance();
        Date fecha = cal.getTime();
        int hora = cal.get(Calendar.HOUR_OF_DAY);
        int minutos = cal.get(Calendar.MINUTE);
        int segundos = cal.get(Calendar.SECOND);
        try {
            tkt = new TicketTimeService().getTicketById(1L);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "ERROR 32");
            return null;
        }
        if (fecha != tkt.getFecha()) {
            tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
        } else if (hora != tkt.getHora()) {
            if (hora == tkt.getHora() + 1) {
                if (minutos > tkt.getMinuto()) {
                    tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
                } else {
                    int xMinuto = 60 - tkt.getMinuto();
                    if ((xMinuto + minutos) > 30) {
                        tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
                    }
                }
            } else {
                tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
            }
        } else if (minutos - tkt.getMinuto() > 30) {
            tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
        }
        IvaVentas iv;
        Configuracion cfg;
        cfg = new ConfiguracionService().getFacturas(1L);
        iv = new IvaVentasService().getUltimaFactura();
        Integer nroFc = iv.getNumeroFactura();
        Integer nroFc2 = cfg.getNumeroFacturaC();
//        if (!nroFc.equals(nroFc2)) {
//            System.out.println("VERIFICAR NO SE REGISTRO ALGUNA FC");
//            JOptionPane.showMessageDialog(null, "ERROR REGISTRANDO FECHA FACTURA");
//            System.exit(0);
//        }
//        iv.getNumeroFactura();
        String token = tkt.getToken();
        String sign = tkt.getSign();
        try {
            LibraryLoader.loadJacobLibrary();
            wsaa = new ActiveXComponent("WSAA");
            System.out.println(Dispatch.get(wsaa, "InstallDir").toString()
                    + " "
                    + Dispatch.get(wsaa, "Version").toString()
            );
            ActiveXComponent wsfev1 = new ActiveXComponent("WSFEv1");
            Dispatch.put(wsfev1, "Cuit", new Variant(cuit));
            Dispatch.put(wsfev1, "Token", new Variant(token));
            Dispatch.put(wsfev1, "Sign", new Variant(sign));
            String cache = "";
            wsdl = "https://servicios1.afip.gov.ar/wsfev1/service.asmx?WSDL";
            Dispatch.call(wsfev1, "Conectar",
                    new Variant(cache),
                    new Variant(wsdl)
            );
            String tipo_cbte = "11";
            Date fechaFc = factura.getFecha();
//            System.out.println(fechaFc);
//            System.exit(0);
            String fechaWs = new SimpleDateFormat("yyyyMMdd").format(fechaFc);
            String concepto = "1";// producto 
            String tipo_doc = tipoD, nro_doc = cuitCli; //tipo y numero
            int cbte_nro = nroFc + 1, //Integer.parseInt(ult.toString()) + 1,
                    cbt_desde = cbte_nro,
                    cbt_hasta = cbte_nro;
            Double importeFc = factura.getTotal(); //100.50
            String imp_total = df.format(importeFc).toString().replaceAll("\\,", "\\.");//"124.00";
            String imp_tot_conc = "0.00";
            String imp_neto = df.format(factura.getGravado()).toString().replaceAll("\\,", "\\.");
            String imp_iva = "0.00";
            int internos = (int) rint(factura.getImpuesto() * 100);
            String imp_trib = "", imp_op_ex = "0";
            if (internos > 0) {
                imp_trib = df.format(factura.getImpuesto()).toString().replaceAll("\\,", "\\.");
            } else {
                imp_trib = "0.00";
            }
            String fecha_cbte = fechaWs, fecha_venc_pago = "";
            String fecha_serv_desde = "", fecha_serv_hasta = "";
            String moneda_id = "PES", moneda_ctz = "1.000";
            Variant ok = Dispatch.call(wsfev1, "CrearFactura",
                    new Variant(concepto), new Variant(tipo_doc),
                    new Variant(nro_doc), new Variant(tipo_cbte),
                    new Variant(pto_vta),
                    new Variant(cbt_desde), new Variant(cbt_hasta),
                    new Variant(imp_total), new Variant(imp_tot_conc),
                    new Variant(imp_neto), new Variant(imp_iva),
                    new Variant(imp_trib), new Variant(imp_op_ex),
                    new Variant(fecha_cbte), new Variant(fecha_venc_pago),
                    new Variant(fecha_serv_desde), new Variant(fecha_serv_hasta),
                    new Variant(moneda_id), new Variant(moneda_ctz));
            if (internos > 0) {
                Variant tributo_id = new Variant(99),
                        tributo_desc = new Variant("Otros Impuestos"),
                        tributo_base_imp = new Variant("0.00"),
                        tributo_alic = new Variant("0.00"),
                        tributo_importe = new Variant(imp_trib);
                Dispatch.call(wsfev1, "AgregarTributo",
                        tributo_id, tributo_desc, tributo_base_imp,
                        tributo_alic, tributo_importe);
            }
//            Variant iva_id = new Variant(5),
//                    iva_base_imp = new Variant(imp_neto),
//                    iva_importe = new Variant(imp_iva);
//            Dispatch.call(wsfev1, "AgregarIva",
//                    iva_id, iva_base_imp, iva_importe);
            Dispatch.put(wsfev1, "Reprocesar", new Variant(false));
            Variant cae = Dispatch.call(wsfev1, "CAESolicitar");
            String requ = Dispatch.get(wsfev1, "XmlRequest").toString();
            String resp = Dispatch.get(wsfev1, "XmlResponse").toString();
            String excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
            String errmsg = Dispatch.get(wsfev1, "ErrMsg").toString();
            String obs = Dispatch.get(wsfev1, "Obs").toString();
            String vto = Dispatch.get(wsfev1, "Vencimiento").toString();
            String resultado = Dispatch.get(wsfev1, "Resultado").toString();
            if (!resultado.equals("A")) {
                JOptionPane.showMessageDialog(null, "Obs: " + obs + "\nError: " + errmsg);
                return e;
            }
            e.setEstado(resultado);
            e.setNumeroFactura(cbte_nro);
            String cae2 = cae.toString();
            Long cae3 = Long.valueOf(cae2);
            e.setCae(cae3);
            String vencCae = sdf.format(new Date());
            if (vto != "" && vto != null) {
                vencCae = vto.substring(6, 8) + "/" + vto.substring(4, 6) + "/" + vto.substring(0, 4);
            }
            Date fven = new Date();
            fven = sdf.parse(vencCae);
            e.setFechaVtoCae(fven);
//            caeLong = Long.valueOf(cae.toString());
            String ruta1 = folder + tipo_cbte
                    + letra + pto_vta
                    + cbte_nro + ".xm1";
            String ruta2 = folder + tipo_cbte
                    + letra + pto_vta
                    + cbte_nro + ".xm2";
            File archivo1 = new File(ruta1);
            File archivo2 = new File(ruta2);
            BufferedWriter bw1, bw2;
            bw1 = new BufferedWriter(new FileWriter(archivo1));
            bw2 = new BufferedWriter(new FileWriter(archivo2));
            bw1.write(requ);
            bw2.write(resp);
            bw1.close();
            bw2.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "EL PROGRAMA SE CERRARÁ");
            System.exit(0);
        }

        return e;
    }

    public static EstadoAfip enviarFacturaMonotributo2(Cliente cliente, TitularCuit titular,
            IvaVentas factura) throws Exception {
        EstadoAfip e = null;
        String cui = titular.getCuit();
        String cuiCli = cliente.getCuit();
        String cuitCli;
        String cuit = cui.substring(0, 2) + cui.substring(3, 11) + cui.substring(12, 13);
        if (cuiCli.equals("0")) {
            cuitCli = "00000000000";
        } else {
            cuitCli = cuiCli.substring(0, 2) + cuiCli.substring(3, 11) + cuiCli.substring(12, 13);
        }

//        System.out.println(factura.getGravado());
//        System.out.println(factura.getImpuesto());
//        System.out.println(factura.getIva());
//        System.out.println(factura.getTotal());
//        System.exit(0);
        String tipoD = String.valueOf(cliente.getTipo());
        String pto_vta = titular.getPutoVenta().toString();
        TicketTime tkt = null;
        String crt = folderCrt + titular.getCrt();
        String key = folderCrt + titular.getKey();
        Calendar cal = Calendar.getInstance();
        Date fecha = cal.getTime();
        int hora = cal.get(Calendar.HOUR_OF_DAY);
        int minutos = cal.get(Calendar.MINUTE);
        int segundos = cal.get(Calendar.SECOND);
        try {
            tkt = new TicketTimeService().getTicketById(1L);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "ERROR 261");
            return e;
        }
        if (fecha != tkt.getFecha()) {
            tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
        } else if (hora != tkt.getHora()) {
            if (hora == tkt.getHora() + 1) {
                if (minutos > tkt.getMinuto()) {
                    tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
                } else {
                    int xMinuto = 60 - tkt.getMinuto();
                    if ((xMinuto + minutos) > 30) {
                        tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
                    }
                }
            } else {
                tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
            }
        } else if (minutos - tkt.getMinuto() > 30) {
            tkt = solicitarNuevoTicket(fecha, hora, minutos, segundos, crt, key);
        }
        IvaVentas iv;
        iv = new IvaVentasService().getUltimaFactura();
        Integer nroFc = iv.getNumeroFactura();
//        iv.getNumeroFactura();
        String token = tkt.getToken();
        String sign = tkt.getSign();
        try {
            LibraryLoader.loadJacobLibrary();
            wsaa = new ActiveXComponent("WSAA");
            System.out.println(Dispatch.get(wsaa, "InstallDir").toString()
                    + " "
                    + Dispatch.get(wsaa, "Version").toString()
            );
            ActiveXComponent wsfev1 = new ActiveXComponent("WSFEv1");
            Dispatch.put(wsfev1, "Cuit", new Variant(cuit));
            Dispatch.put(wsfev1, "Token", new Variant(token));
            Dispatch.put(wsfev1, "Sign", new Variant(sign));
            String cache = "";
            wsdl = "https://servicios1.afip.gov.ar/wsfev1/service.asmx?WSDL";
            Dispatch.call(wsfev1, "Conectar",
                    new Variant(cache),
                    new Variant(wsdl)
            );
            String tipo_cbte = "11";
            Date fechaFc = factura.getFecha();
            System.out.println(fechaFc);
//            System.exit(0);
            String fechaWs = new SimpleDateFormat("yyyyMMdd").format(fechaFc);
            String concepto = "1";// producto 
            String tipo_doc = tipoD, nro_doc = cuitCli; //tipo y numero
            int cbte_nro = nroFc + 1;
            //nroFc + 1; Integer.parseInt(ult.toString()) + 1,
//                     cbte_nro,
//                     cbte_nro;
            String cbt_desde = String.valueOf(cbte_nro);
            String cbt_hasta = String.valueOf(cbte_nro);
            Double importeFc = factura.getTotal(); //100.50
            System.out.println(importeFc);
//            System.exit(0);
            String imp_total = df.format(importeFc).replaceAll("\\,", "\\.");//"124.00";
            String imp_tot_conc = "0.00";
            String imp_neto = df.format(factura.getGravado()).replaceAll("\\,", "\\.");
            String imp_iva = "0.00";
            int internos = (int) rint(factura.getImpuesto() * 100);
            String imp_trib = "", imp_op_ex = "0";
            if (internos > 0) {
                imp_trib = df.format(factura.getImpuesto()).replaceAll("\\,", "\\.");
            } else {
                imp_trib = "0.00";
            }
            System.out.println(cbt_desde);
            System.out.println(cbt_hasta);
            System.out.println(cbte_nro);
//            System.exit(0);
            String fecha_cbte = fechaWs, fecha_venc_pago = "";
            String fecha_serv_desde = "", fecha_serv_hasta = "";
            String moneda_id = "PES", moneda_ctz = "1.000";
            Variant ok = Dispatch.call(wsfev1, "CrearFactura",
                    new Variant(concepto), new Variant(tipo_doc),
                    new Variant(nro_doc), new Variant(tipo_cbte),
                    new Variant(pto_vta),
                    new Variant(cbt_desde), new Variant(cbt_hasta),
                    new Variant(imp_total), new Variant(imp_tot_conc),
                    new Variant(imp_neto), new Variant(imp_iva),
                    new Variant(imp_trib), new Variant(imp_op_ex),
                    new Variant(fecha_cbte), new Variant(fecha_venc_pago),
                    new Variant(fecha_serv_desde), new Variant(fecha_serv_hasta),
                    new Variant(moneda_id), new Variant(moneda_ctz));
            if (internos > 0) {
                Variant tributo_id = new Variant(99),
                        tributo_desc = new Variant("Otros Impuestos"),
                        tributo_base_imp = new Variant("0.00"),
                        tributo_alic = new Variant("0.00"),
                        tributo_importe = new Variant(imp_trib);
                Dispatch.call(wsfev1, "AgregarTributo",
                        tributo_id, tributo_desc, tributo_base_imp,
                        tributo_alic, tributo_importe);
            }
            System.out.println(imp_total);
//            System.exit(0);
//            Variant iva_id = new Variant(5),
//                    iva_base_imp = new Variant(imp_neto),
//                    iva_importe = new Variant(imp_iva);
//            Dispatch.call(wsfev1, "AgregarIva",
//                    iva_id, iva_base_imp, iva_importe);
            Dispatch.put(wsfev1, "Reprocesar", new Variant(false));
            Variant cae = Dispatch.call(wsfev1, "CAESolicitar");
            String requ = Dispatch.get(wsfev1, "XmlRequest").toString();
            String resp = Dispatch.get(wsfev1, "XmlResponse").toString();
            String excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
            String errmsg = Dispatch.get(wsfev1, "ErrMsg").toString();
            String obs = Dispatch.get(wsfev1, "Obs").toString();
            String vto = Dispatch.get(wsfev1, "Vencimiento").toString();
            String resultado = Dispatch.get(wsfev1, "Resultado").toString();
            if (!resultado.equals("A")) {
                JOptionPane.showMessageDialog(null, "Obs: " + obs + "\nError: " + errmsg);
                return e;
            }
            /*
            
            
            if (vto != "" && vto != null) {
                vencCae = vto.substring(6, 8) + "/" + vto.substring(4, 6) + "/" + vto.substring(0, 4);
            }
            
             */
//            99;
            e = new EstadoAfip();
            e.setNumeroFactura(cbte_nro);
            String cae2 = cae.toString();
            Long cae3 = Long.valueOf(cae2);
            e.setCae(cae3);
            String vencCae = sdf.format(new Date());
            e.setEstado(resultado);
            if (vto != "" && vto != null) {
                vencCae = vto.substring(6, 8) + "/" + vto.substring(4, 6) + "/" + vto.substring(0, 4);
            }
            Date fven = new Date();
            fven = sdf.parse(vencCae);
            e.setFechaVtoCae(fven);
//            caeLong = Long.valueOf(cae.toString());
            String ruta1 = folder + tipo_cbte
                    + letra + pto_vta
                    + cbte_nro + ".xm1";
            String ruta2 = folder + tipo_cbte
                    + letra + pto_vta
                    + cbte_nro + ".xm2";
            File archivo1 = new File(ruta1);
            File archivo2 = new File(ruta2);
            BufferedWriter bw1, bw2;
            bw1 = new BufferedWriter(new FileWriter(archivo1));
            bw2 = new BufferedWriter(new FileWriter(archivo2));
            bw1.write(requ);
            bw2.write(resp);
            bw1.close();
            bw2.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "EL PROGRAMA SE CERRARÁ");
            System.exit(0);
        }

        return e;
    }

    private static TicketTime solicitarNuevoTicket(Date fecha, int hora, int minutos,
            int segundos, String crt, String key) {
        wsdl = "https://wsaa.afip.gov.ar/ws/services/LoginCms";
        wsaa = new ActiveXComponent("WSAA");
//        JOptionPane.showMessageDialog(null, "aqui 6");
        TicketTime tkt;
        Boolean leido;
        try {
            tkt = new TicketTimeService().getTicketById(1L);
            leido = true;
        } catch (Exception ex) {
            tkt = new TicketTime();
            leido = false;
        }
//        JOptionPane.showMessageDialog(null, "aqui 7");
        Dispatch.call(wsaa, "Autenticar",
                new Variant("wsfe"),
                new Variant(crt),
                //new Variant(userdir + "/dany2024_a332ed1b47812e2.crt"),
                new Variant(key),
                //new Variant(userdir + "/clave_privada_24249114800_202406170548.key"),
                new Variant(wsdl));
        String excepcion = Dispatch.get(wsaa, "Excepcion").toString();
        String token = Dispatch.get(wsaa, "Token").toString();
        String sign = Dispatch.get(wsaa, "Sign").toString();
//        JOptionPane.showMessageDialog(null, "aqui 8");
        tkt.setFecha(fecha);
        tkt.setHora(hora);
        tkt.setMinuto(minutos);
        tkt.setSegundo(segundos);
        tkt.setSign(sign);
        tkt.setToken(token);
        tkt.setException(excepcion);
//        JOptionPane.showMessageDialog(null, "aqui 9");
        try {
            if (leido) {
                tkt = new TicketTimeService().updateTicket(tkt);
            } else {
                tkt = new TicketTimeService().saveTicket(tkt);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "No se pudo guardar nuevo Ticket");
        }
        System.out.println(tkt);
//        JOptionPane.showMessageDialog(null, "aqui 10");
        return tkt;
    }
}
