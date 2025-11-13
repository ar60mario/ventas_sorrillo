/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.Factura;
import ar.com.gmeventas.entities.RenglonComprobanteCompras;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Mario
 */
public class RenglonComprobanteComprasDAO extends GenericDAO{
    
    public List<RenglonComprobanteCompras> getRenglonesByFactura(Factura f) {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        List<RenglonComprobanteCompras> renglones = null;
        StringBuffer sb = new StringBuffer();
        sb.append("from RenglonComprobanteCompras rf ");
        sb.append("where rf.factura = :f ");
        sb.append("and rf.anulado != true ");
        Query query = session.createQuery(sb.toString());
        query.setParameter("f",  f);
        renglones = (List<RenglonComprobanteCompras>) query.list();
        return renglones;
    }
    
    public List<RenglonComprobanteCompras> getAllRenglonesActivos() {
        List<RenglonComprobanteCompras> rfc = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        // Criteria criteria = session.createCriteria(RenglonComprobanteCompras.class);
        rfc = (List<RenglonComprobanteCompras>) 
                session.createCriteria(RenglonComprobanteCompras.class)
                        .add(Restrictions.eq("anulado", false))
                        .list();
//        criteria.add(Restrictions.eq("anulado", false));
        //rfc = criteria.list();
        return rfc;
    }
    
    public List<RenglonComprobanteCompras> getComprasEntreFechas(Date de, Date al) {
        List<RenglonComprobanteCompras> rfc = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(RenglonComprobanteCompras.class);
        Criteria crit1 = criteria.createCriteria("comprobante");
//        crit1.add(Restrictions.eq("anulado", false));
        crit1.add(Restrictions.between("fecha", de, al));
        rfc = (List<RenglonComprobanteCompras>) criteria.list();
        return rfc;
    }
}
