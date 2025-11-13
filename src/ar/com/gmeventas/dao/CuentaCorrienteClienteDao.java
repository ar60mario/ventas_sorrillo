package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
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
public class CuentaCorrienteClienteDao extends GenericDAO {
    
    public List<CuentaCorrienteCliente> getMovimientosEntreFechasByCliente(Cliente cliente, Date fd, Date fa) {
        List<CuentaCorrienteCliente> movim = null;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        movim = (List<CuentaCorrienteCliente>) 
                session.createCriteria(CuentaCorrienteCliente.class)
                        .add(Restrictions.eq("cliente", cliente))
                        .add(Restrictions.between("fecha", fd, fa))
                        .addOrder(Order.asc("fecha"))
                        .addOrder(Order.asc("id"))
//                        .addOrder(Order.asc("letraNumero"))
                        .list();
        return movim;
    }
    
//    public List<ComprobanteCompras> getAllComprobanteComprasActivas() {
//        List<ComprobanteCompras> fact = null;
//        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
//        fact = (List<ComprobanteCompras>) 
//                session.createCriteria(ComprobanteCompras.class)
//                        .add(Restrictions.eq("anulado", false))
//                        .list();
//        return fact;
//    }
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
