package ar.com.gmeventas.services;

import ar.com.gmeventas.bo.ComprobanteVentaBO;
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
public class ComprobanteVentaService {
    
    private ComprobanteVentaBO bo = new ComprobanteVentaBO();
    
    public void saveFactura(ComprobanteVenta iv, List<RenglonComprobanteVenta> rf) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
//        IvaVentasBO ivaBO = new IvaVentasBO();
        ComprobanteVenta ivaVentas = bo.saveIvaVentas(iv);
        Boolean bolean = true;
        for (RenglonComprobanteVenta renglon : rf) {
            renglon.setComprobanteVenta(ivaVentas);
            try {
                RenglonComprobanteVentaBO rbo = new RenglonComprobanteVentaBO();
                rbo.saveRenglon(renglon);
            } catch (Exception ex) {
                bolean = false;
                tx.rollback();
                throw new Exception(ex);
            }
        }
        if (bolean) {
            tx.commit();
        }
    }
    
    public ComprobanteVenta saveIvaVentas(ComprobanteVenta ivaVentas) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            ivaVentas = bo.saveIvaVentas(ivaVentas);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return ivaVentas;
    }

    public List<ComprobanteVenta> getAllIvaVentas() throws Exception {
        List<ComprobanteVenta> ivaVentas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            ivaVentas = bo.getAllIvaVentas();
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return ivaVentas;
    }
    
    public List<ComprobanteVenta> getAllFacturas2() throws Exception {
        List<ComprobanteVenta> ivaVentas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            ivaVentas = bo.getAllFacturas2();
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return ivaVentas;
    }
    
    public List<ComprobanteVenta> getAllIvaVentasByCodigoYFecha(Long cod,Date fechaDe,Date FechaA) throws Exception {
        List<ComprobanteVenta> ivaVentas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            ivaVentas = bo.getAllIvaVentasByCodigoYFecha();
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return ivaVentas;
    }
    
    public List<ComprobanteVenta> getFacturasEntreFechas(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getFacturasEntreFechas(fd, fa);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
    
    public List<ComprobanteVenta> getSoloFacturasAyB_EntreFechas(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getSoloFacturasAyB_EntreFechas(fd, fa);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
    
    public ComprobanteVenta getFacturaById(Long id) throws Exception {
        ComprobanteVenta fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getFacturaById(id);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
    
    public List<ComprobanteVenta> getFacturasEntreFechasPorNro(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getFacturasEntreFechasPorNro(fd, fa);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
    
    public List<ComprobanteVenta> getFacturasEntreFechasOrderByCliente(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getFacturasEntreFechasOrderByCliente(fd, fa);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
    
    public void saveListaFacturas(List<ComprobanteVenta> facturas) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            bo.saveListaFacturas(facturas);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
    }
    
    public ComprobanteVenta getFacturaByNumero(String letra,Integer sucursal, Integer numero) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteVenta ivaVentas = null;
        try {
            ivaVentas = bo.getFacturaByNumero(letra,sucursal,numero);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return ivaVentas;
    }
    
    public ComprobanteVenta getUltimaFactura() throws Exception {
        ComprobanteVenta fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            fact = bo.getUltimaFactura();
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return fact;
    }
}
