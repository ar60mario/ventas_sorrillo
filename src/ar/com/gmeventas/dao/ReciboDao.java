package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.Recibo;
import ar.com.gmeventas.entities.TipoDePago;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import org.hibernate.Session;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.criterion.Order;


public class ReciboDao extends GenericDAO{

    public List<Recibo> getAllRecibosByFecha(Date de, Date al) {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(Recibo.class);
        criteria.add(Restrictions.between("fecha", de, al));
        criteria.addOrder(Order.asc("numero"));
        return (List<Recibo>) criteria.list();
    }
    
    public List<Recibo> getAllRecibosByFechaAndTipo(TipoDePago tipo, Date de, Date al) {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(Recibo.class);
        criteria.add(Restrictions.between("fecha", de, al));
        criteria.add(Restrictions.eq("tipoDePago", tipo));
        criteria.addOrder(Order.asc("numero"));
        return (List<Recibo>) criteria.list();
    }
    
//    public Cliente getByCuit(String cuit) {
//        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
//        Criteria criteria = session.createCriteria(Cliente.class);
//        criteria.add(Restrictions.eq("cuit", cuit));
//        Cliente cliente = (Cliente) criteria.uniqueResult();
//        return cliente;
//    }
//
//    public Cliente getByCodigo(String codigo) {
//        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
//        Criteria criteria = session.createCriteria(Cliente.class);
//        criteria.add(Restrictions.eq("codigo", codigo));
//        
//        Cliente cliente = (Cliente) criteria.uniqueResult();
//        return cliente;
//    }
//    

//    public List<Cliente> getClientesByFiltro(String filtro) {
//        List<Cliente> clientes = null;
//        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
//        
//        StringBuffer sb = new StringBuffer();
//        sb.append("from Cliente clie ");
//        sb.append("where clie.razonSocial like :filtro ");
//        sb.append("order by clie.razonSocial asc");
//        
//        Query query = session.createQuery(sb.toString());
//        query.setParameter("filtro", "%"+filtro+"%");
//        
//        clientes = (List<Cliente>) query.list();
//                
//        return clientes;
//    }
//    
//    public List<Cliente> getUltimoCliente() {
//        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
//        Criteria criteria = session.createCriteria(Cliente.class);
////        criteria.add(Restrictions.eq("codigo", codigo));
////        criteria.addOrder(Order.desc("codigo"));
//        List<Cliente> clientes = (List<Cliente>) criteria.list();
//        return clientes;
//    }
}
