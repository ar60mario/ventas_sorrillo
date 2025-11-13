package ar.com.gmeventas.services;

import ar.com.gmeventas.bo.ClienteBO;
import ar.com.gmeventas.bo.ComprobanteVentaBO;
import ar.com.gmeventas.bo.ConfiguracionBO;
import ar.com.gmeventas.bo.CuentaCorrienteClienteBo;
import ar.com.gmeventas.bo.ProductoBO;
import ar.com.gmeventas.bo.RenglonComprobanteVentaBO;
import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author MARIO
 */
public class VentaService {

    public Integer grabarComprobanteCompleto(Cliente cliente, Configuracion config, ComprobanteVenta comprobante,
            List<RenglonComprobanteVenta> renglones, CuentaCorrienteCliente ccc) throws Exception {
        Integer resultado = 1; // 0 error 1 ok
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            new ClienteBO().updateCliente(cliente);
//            JOptionPane.showMessageDialog(null, "UPDT CLIENTE");
            new ConfiguracionBO().updateConfiguracion(config);
//            JOptionPane.showMessageDialog(null, "UPDT CONFIG");
            comprobante = new ComprobanteVentaBO().saveIvaVentas(comprobante);
//            JOptionPane.showMessageDialog(null, "GRABA COMPROB");
            for (RenglonComprobanteVenta rcv : renglones) {
                Producto p = rcv.getProducto();
                Float stk = p.getStock();
                Float can = rcv.getCantidad();
                p.setStock(stk - can);
                p = new ProductoBO().updateProducto(p);
//                JOptionPane.showMessageDialog(null, "UPDT PRODU STK");
                rcv.setComprobanteVenta(comprobante);
                rcv.setProducto(p);
                new RenglonComprobanteVentaBO().saveRenglon(rcv);
//                JOptionPane.showMessageDialog(null, "GRABA RENGLON");
            }
            new CuentaCorrienteClienteBo().saveCuentaCorrienteCliente(ccc);
//            JOptionPane.showMessageDialog(null, "GRABA CTA CTE");
            tx.commit();
        } catch (Exception ex) {
            Logger.getLogger(VentaService.class.getName()).log(Level.SEVERE, null, ex);
            tx.rollback();
            throw new Exception(ex);
        }
        return resultado;
    }
}
