package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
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
public class RenglonComprobanteVentaDAO extends GenericDAO{
    
    
    public List<RenglonComprobanteVenta> getRenglonFacturaFromIvaVentas(ComprobanteVenta idIva) {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        List<RenglonComprobanteVenta> renglones = null;
        StringBuffer sb = new StringBuffer();
        sb.append("from RenglonComprobanteVenta rf ");
        sb.append("where rf.comprobanteVenta = :idIva ");
//        sb.append("and rf.fechaPeriodo = :anio ");
        sb.append("order by rf.itemNro asc");
        
        Query query = session.createQuery(sb.toString());
        query.setParameter("idIva",  idIva );
//        query.setParameter("anio", anio);
        
        renglones = (List<RenglonComprobanteVenta>) query.list();
                
        return renglones;
    }
    
    public List<RenglonComprobanteVenta> getRenglonesActivosEntreFechas(Date d1, Date d2) {
        List<RenglonComprobanteVenta> rfc = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(RenglonComprobanteVenta.class);
        Criteria criteria1 = criteria.createCriteria("ivaVentas");
        criteria1.add(Restrictions.between("fecha", d1, d2));
//        criteria.add(Restrictions.eq("anulado", false));
        rfc = criteria.list();
        return rfc;
    }
}
