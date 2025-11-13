package ar.com.gmeventas.dao;

import ar.com.gmeventas.entities.TipoDePago;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

/**
 *
 * @author Mar y Mar Informatica
 */
public class TipoDePagoDao extends GenericDAO{
    
    public List<TipoDePago> getAllTipoDePago() throws HibernateException {
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Criteria criteria = session.createCriteria(TipoDePago.class);
        criteria.addOrder(Order.asc("codigo"));
        return criteria.list();
    }
    
}
