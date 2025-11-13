package ar.com.gmeventas.services;

import ar.com.gmeventas.bo.CobranzaBo;
import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import ar.com.gmeventas.entities.Recibo;
import ar.com.gmeventas.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author MARIO
 */
public class CobranzaService {
    
    private CobranzaBo cbo = new CobranzaBo();
    
    public Integer grabarReciboCompleto(Recibo recibo, Cliente cliente, CuentaCorrienteCliente ctaCte, 
            Configuracion cfg) throws Exception{
        Integer resultado = 1;
        Session session = HibernateUtils.getSessionFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            cbo.grabarReciboCompleto(recibo, cliente, ctaCte, cfg);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
            throw new Exception(ex);
        }
        return resultado;
    }
}
