package ar.com.gmeventas.services;

import ar.com.gmeventas.bo.RenglonComprobanteVentaBO;
import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Mario
 */
public class RenglonComprobanteVentaService {
    
    
    public void saveRenglon(RenglonComprobanteVenta renglon) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try{
            RenglonComprobanteVentaBO bo = new RenglonComprobanteVentaBO();
            bo.saveRenglon(renglon);
            tx.commit();
        }catch(Exception ex){
            tx.rollback();
            throw new Exception (ex);
        }
    }
    
    public List<RenglonComprobanteVenta> getAllRenglonFacturaFromIvaVentas(ComprobanteVenta idIvaVentas) throws Exception {
        List<RenglonComprobanteVenta> renglonFactura = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            renglonFactura = new RenglonComprobanteVentaBO().getAllRenglonFacturaFromIvaVentas(idIvaVentas);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return renglonFactura;
    }
    
    public List<RenglonComprobanteVenta> getRenglonesActivosEntreFechas(Date d1, Date d2) throws Exception {
        List<RenglonComprobanteVenta> renglones = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try{
            renglones = new RenglonComprobanteVentaBO().getRenglonesActivosEntreFechas(d1, d2);
            tx.commit();
        }catch(Exception ex){
            tx.rollback();
            throw new Exception (ex);
        }
        return renglones;
    }
}
