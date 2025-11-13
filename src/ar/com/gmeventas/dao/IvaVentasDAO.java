package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.IvaVentas;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

public class IvaVentasDAO extends GenericDAO {

    public List<IvaVentas> getFacturasEntreFechas(Date fd, Date fa) {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<IvaVentas>) session.createCriteria(IvaVentas.class)
                .add(Restrictions.between("fecha", fd, fa))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<IvaVentas> getSoloFacturasAyB_EntreFechas(Date fd, Date fa) {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<IvaVentas>) session.createCriteria(IvaVentas.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.or(Restrictions.eq("tipoDoc", 6), Restrictions.eq("tipoDoc", 1),
                        Restrictions.eq("tipoDoc", 11)))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public IvaVentas getFacturaById(Long id) {
        IvaVentas fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (IvaVentas) session.createCriteria(IvaVentas.class)
                .add(Restrictions.eq("id", id))
                .uniqueResult();
        return fact;
    }
    
    public IvaVentas getUltimaFactura() {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(IvaVentas.class);
        criteria.add(Restrictions.eq("tipoDoc", 11));
        criteria.addOrder(Order.desc("id"));
        criteria.setMaxResults(2);
        fact = criteria.list();
        return fact.get(0);
    }

    public List<IvaVentas> getAllFacturas2() {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<IvaVentas>) session.createCriteria(IvaVentas.class)
                //                        .add(Restrictions.lt("id", 20000L))
                //                        .add(Restrictions.gt("id", 47000L))
                //                        .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<IvaVentas> getFacturasEntreFechasPorNro(Date fd, Date fa) {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<IvaVentas>) session.createCriteria(IvaVentas.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("letra"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public List<IvaVentas> getFacturasEntreFechasOrderByCliente(Date fd, Date fa) {
        List<IvaVentas> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<IvaVentas>) session.createCriteria(IvaVentas.class)
                .add(Restrictions.between("fecha", fd, fa))
                .add(Restrictions.gt("total", 0.00))
                .addOrder(Order.asc("cliente"))
                .addOrder(Order.asc("fecha"))
                .addOrder(Order.asc("numeroFactura"))
                .list();
        return fact;
    }

    public IvaVentas getByLetraNumero(String letra, Integer sucursal, Integer numero) {
        IvaVentas factura = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        StringBuffer sb = new StringBuffer();
        sb.append("from IvaVentas iv ");
        sb.append("where iv.letra = '" + letra + "' and iv.numeroSucursal = '"
                + sucursal + "' and iv.numeroFactura = '" + numero + "' ");
        Query query = session.createQuery(sb.toString());
        factura = (IvaVentas) query.uniqueResult();
        return factura;
    }
}
