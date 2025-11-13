package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.CuentaCorrienteClienteDao;
import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import org.hibernate.HibernateException;

/**
 *
 * @author Mario
 */
public class CuentaCorrienteClienteBo {

    private CuentaCorrienteClienteDao dao = new CuentaCorrienteClienteDao();
//    private static final Logger logger = Logger.getLogger("FcBO");
//

    public void saveCuentaCorrienteCliente(CuentaCorrienteCliente ccc) throws Exception {
        try {
            dao.save(ccc);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
    }

    public List<CuentaCorrienteCliente> getMovimientosEntreFechasByCliente(Cliente cliente, Date de, Date al) throws Exception {
        List<CuentaCorrienteCliente> fact = null;
        try {
            fact = (List<CuentaCorrienteCliente>) dao.getMovimientosEntreFechasByCliente(cliente, de, al);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }
    
//    public void deleteComprobanteCompras(ComprobanteCompras factura) throws Exception {
//        try {
//            dao.delete(factura);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//    }
//
//    public ComprobanteCompras updateComprobanteCompras(ComprobanteCompras factura) throws Exception {
//        ComprobanteCompras cco = null;
//        try {
//            cco = (ComprobanteCompras) dao.update(factura);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return cco;
//    }
//    
//    public void saveComprobanteComprasCompleta(ComprobanteCompras f, List<RenglonComprobanteCompras> renglones) throws Exception {
//        CuentaCorrienteClienteBo fBo = new CuentaCorrienteClienteBo();
//        ComprobanteCompras fa = fBo.saveComprobanteCompras(f);
//        for(RenglonComprobanteCompras r:renglones){
//            r.setComprobante(fa);
//            RenglonComprobanteComprasBO rBo = new RenglonComprobanteComprasBO();
//            rBo.saveRenglon(r);
//        }
//    }
//    
//    public List<ComprobanteCompras> getAllComprobanteCompras() throws Exception {
//        List<ComprobanteCompras> fact = null;
//        try {
//            fact = (List<ComprobanteCompras>) dao.getAll(ComprobanteCompras.class);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return fact;
//    }
//    
//    public List<ComprobanteCompras> getAllComprobanteComprasActivas() throws Exception {
//        List<ComprobanteCompras> fact = null;
//        try {
//            fact = dao.getAllComprobanteComprasActivas();
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return fact;
//    }
//    
//    public List<ComprobanteCompras> getComprobanteComprassEntreFechas(Date de, Date al) throws Exception {
//        List<ComprobanteCompras> fact = null;
//        try {
//            fact = dao.getComprobanteComprassEntreFechas(de, al);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return fact;
//    }
}
