/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.ComprobanteComprasDAO;
import ar.com.gmeventas.entities.ComprobanteCompras;
import ar.com.gmeventas.entities.RenglonComprobanteCompras;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import org.hibernate.HibernateException;

/**
 *
 * @author Mario
 */
public class ComprobanteComprasBO {

    private final ComprobanteComprasDAO dao = new ComprobanteComprasDAO();
    private static final Logger logger = Logger.getLogger("FcBO");

    public ComprobanteCompras saveComprobanteCompras(ComprobanteCompras factura) throws Exception {
        ComprobanteCompras fact = null;
        try {
            fact = (ComprobanteCompras) dao.save(factura);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }
    
    public void deleteComprobanteCompras(ComprobanteCompras factura) throws Exception {
        try {
            dao.delete(factura);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
    }

    public ComprobanteCompras updateComprobanteCompras(ComprobanteCompras factura) throws Exception {
        ComprobanteCompras cco = null;
        try {
            cco = (ComprobanteCompras) dao.update(factura);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return cco;
    }
    
    public void saveComprobanteComprasCompleta(ComprobanteCompras f, List<RenglonComprobanteCompras> renglones) throws Exception {
        ComprobanteComprasBO fBo = new ComprobanteComprasBO();
        ComprobanteCompras fa = fBo.saveComprobanteCompras(f);
        for(RenglonComprobanteCompras r:renglones){
            r.setComprobante(fa);
            RenglonComprobanteComprasBO rBo = new RenglonComprobanteComprasBO();
            rBo.saveRenglon(r);
        }
    }
    
    public List<ComprobanteCompras> getAllComprobanteCompras() throws Exception {
        List<ComprobanteCompras> fact = null;
        try {
            fact = (List<ComprobanteCompras>) dao.getAll(ComprobanteCompras.class);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }
    
    public List<ComprobanteCompras> getAllComprobanteComprasActivas() throws Exception {
        List<ComprobanteCompras> fact = null;
        try {
            fact = dao.getAllComprobanteComprasActivas();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }
    
    public List<ComprobanteCompras> getComprobanteComprassEntreFechas(Date de, Date al) throws Exception {
        List<ComprobanteCompras> fact = null;
        try {
            fact = dao.getComprobanteComprassEntreFechas(de, al);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }
}
