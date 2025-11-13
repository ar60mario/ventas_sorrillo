package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.ComprobanteVentaDAO;
import ar.com.gmeventas.entities.ComprobanteVenta;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import org.hibernate.HibernateException;

/**
 *
 * @author Marcela
 */
public class ComprobanteVentaBO {

    private final ComprobanteVentaDAO dao = new ComprobanteVentaDAO();

    private static final Logger logger = Logger.getLogger("IvaVentasBO");

    public ComprobanteVenta saveIvaVentas(ComprobanteVenta ivaVentas) throws Exception {
        try {
            ivaVentas = (ComprobanteVenta) dao.save(ivaVentas);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return ivaVentas;
    }
    
    public ComprobanteVenta getUltimaFactura() throws Exception {
        ComprobanteVenta ivaVentas = null;
        try {
            ivaVentas = (ComprobanteVenta) dao.getUltimaFactura();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return ivaVentas;
    }

    public List<ComprobanteVenta> getAllIvaVentas() throws Exception {

        List<ComprobanteVenta> listIvaVentas = null;

        try {
            listIvaVentas = dao.getAll(ComprobanteVenta.class);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return listIvaVentas;

    }

    public List<ComprobanteVenta> getAllFacturas2() throws Exception {

        List<ComprobanteVenta> listIvaVentas = null;

        try {
            listIvaVentas = dao.getAllFacturas2();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return listIvaVentas;

    }

    public List<ComprobanteVenta> getAllIvaVentasByCodigoYFecha() throws Exception {
        List<ComprobanteVenta> listIvaVentas = null;

        try {
            listIvaVentas = dao.getAll(ComprobanteVenta.class);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return listIvaVentas;
    }

    public List<ComprobanteVenta> getFacturasEntreFechas(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        try {
            fact = (List<ComprobanteVenta>) dao.getFacturasEntreFechas(fd, fa);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }

    public List<ComprobanteVenta> getSoloFacturasAyB_EntreFechas(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        try {
            fact = (List<ComprobanteVenta>) dao.getSoloFacturasAyB_EntreFechas(fd, fa);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }

    public ComprobanteVenta getFacturaById(Long id) throws Exception {
        ComprobanteVenta fact = null;
        try {
            fact = (ComprobanteVenta) dao.getFacturaById(id);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }

    public List<ComprobanteVenta> getFacturasEntreFechasPorNro(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        try {
            fact = (List<ComprobanteVenta>) dao.getFacturasEntreFechasPorNro(fd, fa);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }

    public List<ComprobanteVenta> getFacturasEntreFechasOrderByCliente(Date fd, Date fa) throws Exception {
        List<ComprobanteVenta> fact = null;
        try {
            fact = (List<ComprobanteVenta>) dao.getFacturasEntreFechasOrderByCliente(fd, fa);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return fact;
    }

    public void saveListaFacturas(List<ComprobanteVenta> facturas) throws Exception {
        if (facturas != null && !facturas.isEmpty()) {
            for (ComprobanteVenta iv : facturas) {
                try {
                    dao.save(iv);
                } catch (HibernateException ex) {
                    throw new Exception("Ha ocurrido un problema intentando guardar Factura.\nPor favor intente nuevamente mas tarde.");
                }
            }
        }
    }

    public ComprobanteVenta getFacturaByNumero(String letra, Integer sucursal, Integer numero) throws Exception {
        ComprobanteVenta ivaVentas = null;
        try {
            ivaVentas = (ComprobanteVenta) dao.getByLetraNumero(letra, sucursal, numero);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return ivaVentas;
    }
}
