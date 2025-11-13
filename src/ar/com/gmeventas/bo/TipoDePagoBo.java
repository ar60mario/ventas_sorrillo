package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.TipoDePagoDao;
import ar.com.gmeventas.entities.TipoDePago;
import java.util.List;
import org.hibernate.HibernateException;

/**
 *
 * @author Mar y Mar Informatica
 */
public class TipoDePagoBo {
    
    private final TipoDePagoDao dao = new TipoDePagoDao();

    public List<TipoDePago> getAllTipoDePago()  throws Exception {
        List<TipoDePago> tipos = null;
        try{
            tipos = (List<TipoDePago>) dao.getAllTipoDePago();
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return tipos;
    }
    //
    
    
//    public Domicilio saveDomicilio(Domicilio domicilioCliente) throws Exception {
//        
//        Domicilio domic = null;
//        
//        try{
//            domic = (Domicilio) dao.save(domicilioCliente);
//        }catch(HibernateException ex){
//            throw new Exception(ex);
//        }
//        
//        return domic;
//        
//    }
//
//    public Domicilio updateDomicilio(Domicilio domicilio) throws Exception {
//        try{
//            domicilio = (Domicilio) dao.update(domicilio);
//        }catch(HibernateException ex){
//            throw new Exception(ex);
//        }
//        return domicilio;
//    }
}
