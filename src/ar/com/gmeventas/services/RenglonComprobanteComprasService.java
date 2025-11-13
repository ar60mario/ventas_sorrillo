/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.services;

import ar.com.gmeventas.bo.RenglonComprobanteComprasBO;
import ar.com.gmeventas.entities.RenglonComprobanteCompras;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Mario
 */
public class RenglonComprobanteComprasService {
    
    public List<RenglonComprobanteCompras> getComprasEntreFechas(Date de, Date al) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        RenglonComprobanteComprasBO fBo = new RenglonComprobanteComprasBO();
        List<RenglonComprobanteCompras> renglones = null;
        try {
            renglones = fBo.getComprasEntreFechas(de, al);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return renglones;
    }
/*
    public void deleteComprobanteCompras(ComprobanteCompras fc) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        try {
            fBo.deleteComprobanteCompras(fc);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
    }

    public ComprobanteCompras updateComprobanteCompras(ComprobanteCompras fc) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        ComprobanteCompras cco = null;
        try {
            cco = fBo.updateComprobanteCompras(fc);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return cco;
    }
    
    public List<ComprobanteCompras> getAllComprobanteCompras() throws Exception {
        List<ComprobanteCompras> facturas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        try {
            facturas = fBo.getAllComprobanteCompras();
            tx.commit();
        } catch (HibernateException ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return facturas;
    }
    
    public List<ComprobanteCompras> getAllComprobanteComprasActivas() throws Exception {
        List<ComprobanteCompras> facturas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        try {
            facturas = fBo.getAllComprobanteComprasActivas();
            tx.commit();
        } catch (HibernateException ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return facturas;
    }
    
    public List<ComprobanteCompras> getComprobanteComprassEntreFechas(Date de, Date al) throws Exception {
        List<ComprobanteCompras> facturas = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        try {
            facturas = fBo.getComprobanteComprassEntreFechas(de, al);
            tx.commit();
        } catch (HibernateException ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return facturas;
    }
    
    /*   
    public void saveNotaCredito(IvaVentas iv, List<RenglonNotaCredito> rf) throws Exception {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        IvaVentasBO ivaBO = new IvaVentasBO();
        IvaVentas ivaVentas = ivaBO.saveIvaVentas(iv);
        Boolean bolean = true;
        for (RenglonNotaCredito renglon : rf) {
            renglon.setIvaVentas(ivaVentas);
            try {
                RenglonNotaCreditoBO bo = new RenglonNotaCreditoBO();
                bo.saveRenglon(renglon);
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
    
     */
}
