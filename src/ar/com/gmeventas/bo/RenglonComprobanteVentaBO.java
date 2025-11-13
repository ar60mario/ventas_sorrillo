package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.RenglonComprobanteVentaDAO;
import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import org.hibernate.HibernateException;

/**
 *
 * @author Mario
 */
public class RenglonComprobanteVentaBO {

    private final RenglonComprobanteVentaDAO dao = new RenglonComprobanteVentaDAO();

    private static final Logger logger = Logger.getLogger("RenglonComprobanteVentaBO");

    public RenglonComprobanteVenta saveRenglon(RenglonComprobanteVenta renglonFactura) throws Exception {
        try {
            dao.save(renglonFactura);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return renglonFactura;
    }

    public List<RenglonComprobanteVenta> getAllRenglonFacturaFromIvaVentas(ComprobanteVenta idIvaVentas) throws Exception {
        List<RenglonComprobanteVenta> listRenglonFactura = null;
        try {
            listRenglonFactura = dao.getRenglonFacturaFromIvaVentas(idIvaVentas);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return listRenglonFactura;
    }
    
    public List<RenglonComprobanteVenta> getRenglonesActivosEntreFechas(Date d1, Date d2) throws Exception {
        List<RenglonComprobanteVenta> renglones = null;
        try {
            renglones = dao.getRenglonesActivosEntreFechas(d1, d2);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return renglones;
    }
    
    /*
     public void saveFacturaYRenglones(IvaVentas iv, List<RenglonFactura> rf) throws Exception {
     dao.save(iv)
     if(listaClientes != null && !listaClientes.isEmpty()){
     for(Cliente cliente : listaClientes){
     Domicilio domicilio = cliente.getDomicilio();
     try{
     domicilio = db.saveDomicilio(domicilio);
     cliente.setDomicilio(domicilio);
     dao.save(cliente);
     }catch(HibernateException ex){
     throw new Exception("Ha ocurrido un problema intentando guardar el Cliente.\nPor favor intente nuevamente mas tarde.");
     }
     }
     }
     }
     */
}
