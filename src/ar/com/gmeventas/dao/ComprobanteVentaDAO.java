package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Mario
 */
public class ComprobanteVentaDAO extends GenericDAO {

    public List<ComprobanteVenta> getFacturasEntreFechas(Date fd, Date fa) {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteVenta>) session.createCriteria(ComprobanteVenta.class)
                .add(Restrictions.between("fecha", fd, fa))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<ComprobanteVenta> getSoloFacturasAyB_EntreFechas(Date fd, Date fa) {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteVenta>) session.createCriteria(ComprobanteVenta.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.or(Restrictions.eq("tipoDoc", 6), Restrictions.eq("tipoDoc", 1),
                        Restrictions.eq("tipoDoc", 11)))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public ComprobanteVenta getFacturaById(Long id) {
        ComprobanteVenta fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (ComprobanteVenta) session.createCriteria(ComprobanteVenta.class)
                .add(Restrictions.eq("id", id))
                .uniqueResult();
        return fact;
    }
    
    public ComprobanteVenta getUltimaFactura() {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(ComprobanteVenta.class);
        criteria.add(Restrictions.eq("tipoDoc", 11));
        criteria.addOrder(Order.desc("id"));
        criteria.setMaxResults(2);
        fact = criteria.list();
        return fact.get(0);
    }

    public List<ComprobanteVenta> getAllFacturas2() {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteVenta>) session.createCriteria(ComprobanteVenta.class)
                //                        .add(Restrictions.lt("id", 20000L))
                //                        .add(Restrictions.gt("id", 47000L))
                //                        .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<ComprobanteVenta> getFacturasEntreFechasPorNro(Date fd, Date fa) {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteVenta>) session.createCriteria(ComprobanteVenta.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<ComprobanteVenta> getFacturasEntreFechasOrderByCliente(Date fd, Date fa) {
        List<ComprobanteVenta> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteVenta>) session.createCriteria(ComprobanteVenta.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("cliente"))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public ComprobanteVenta getByLetraNumero(String letra, Integer sucursal, Integer numero) {
        ComprobanteVenta factura = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        StringBuffer sb = new StringBuffer();
        sb.append("from ComprobanteVenta iv ");
        sb.append("where iv.letra = '" + letra + "' and iv.numeroSucursal = '"
                + sucursal + "' and iv.numeroFactura = '" + numero + "' ");
        Query query = session.createQuery(sb.toString());
        factura = (ComprobanteVenta) query.uniqueResult();
        return factura;
    }
}
