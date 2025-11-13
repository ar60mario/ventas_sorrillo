/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.ComprobanteCompras;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Mario
 */
public class ComprobanteComprasDAO extends GenericDAO {
    
    public List<ComprobanteCompras> getComprobanteComprassEntreFechas(Date fd, Date fa) {
        List<ComprobanteCompras> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteCompras>) 
                session.createCriteria(ComprobanteCompras.class)
                        .add(Restrictions.between("fecha", fd, fa))
                        .addOrder(Order.asc("fecha"))
                        .addOrder(Order.asc("proveedor"))
                        .addOrder(Order.asc("letraNumero"))
                        .list();
        return fact;
    }
    
    public List<ComprobanteCompras> getAllComprobanteComprasActivas() {
        List<ComprobanteCompras> fact = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        fact = (List<ComprobanteCompras>) 
                session.createCriteria(ComprobanteCompras.class)
                        .add(Restrictions.eq("anulado", false))
                        .list();
        return fact;
    }
    /*
    public IvaVentas getComprobanteComprasByLetraNumero(String letra, Integer numero){
        IvaVentas factura = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        factura = (IvaVentas)
                session.createCriteria(IvaVentas.class)
                .add(Restrictions.and(Restrictions.eq("letra", letra)
                        ,Restrictions.eq("numeroComprobanteCompras", numero)))
                .uniqueResult();
        return factura;
    }*/
}
