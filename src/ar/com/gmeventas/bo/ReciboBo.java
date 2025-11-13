package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.ReciboDao;
import ar.com.gmeventas.entities.Recibo;
import ar.com.gmeventas.entities.TipoDePago;
import ar.com.gmeventas.util.HibernateUtils;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class ReciboBo {

    private ReciboDao dao = new ReciboDao();

    public Recibo saveRecibo(Recibo recibo) throws Exception {

        try {
            recibo = (Recibo) dao.save(recibo);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return recibo;
    }

    public List<Recibo> getAllRecibosByFecha(Date de, Date al) throws Exception {
        List<Recibo> recibos = null;

        try {
            recibos = dao.getAllRecibosByFecha(de, al);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return recibos;
    }

    public List<Recibo> getAllRecibosByFechaAndTipo(TipoDePago tipo, Date de, Date al) throws Exception {
        List<Recibo> recibos = null;

        try {
            recibos = dao.getAllRecibosByFechaAndTipo(tipo, de, al);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return recibos;
    }

//    private final ClienteDAO dao = new ClienteDAO();
//
//    private static final Logger logger = Logger.getLogger("ClienteBO");
//
//
//    public void updateCliente(Cliente cliente) throws Exception {
//
//        // Primero guardo la dirección del administrador.
//        DomicilioBO domicilioBO = new DomicilioBO();
//        Domicilio domicilioCliente = cliente.getDomicilio();
//        domicilioCliente = domicilioBO.updateDomicilio(domicilioCliente);
//        cliente.setDomicilio(domicilioCliente);
//
//        try {
//            cliente = (Cliente) dao.update(cliente);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//
//    }
//
//    public List<Cliente> getClienteByPagina(int paginaActual) throws Exception {
//
//        List<Cliente> listadoClientes = null;
//        int start = 0;
//        if (paginaActual > 1) {
//            start = ((paginaActual - 1) * Constantes.MAX_RESULTS) + 1;
//        }
//
//        try {
//            listadoClientes = dao.getAll(Cliente.class, start);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//
//        return listadoClientes;
//
//    }
//
//    public int getClientesCount() throws Exception {
//
//        int cantidad = 0;
//
//        try {
//            cantidad = dao.getCount(Cliente.class);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//
//        return cantidad;
//
//    }
//
//    public void deleteCliente(Cliente cliente) throws Exception {
//
//        try {
//            dao.delete(cliente);
//
//        } catch (HibernateException ex) {
//
//            throw new Exception(ex);
//        }
//    }
//
//    public Cliente getClienteByCuit(String cuit) throws Exception {
//        Cliente cliente = null;
//        try {
//            cliente = dao.getByCuit(cuit);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return cliente;
//    }
//
//    public Cliente getClienteByCodigo(String codigo) throws Exception {
//        Cliente cliente = null;
//        try {
//            cliente = dao.getByCodigo(codigo);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return cliente;
//    }
//
//    public List<Cliente> getClientesOrdenado() throws Exception {
//
//        List<Cliente> listadoClientes = null;
//        try {
//            listadoClientes = dao.getAllClientesOrdenado();
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return listadoClientes;
//
//    }
//
//    public List<Cliente> getClientesByFiltro(String filtro) throws Exception {
//        List<Cliente> clientes = null;
//        try {
//            clientes = dao.getClientesByFiltro(filtro);
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        return clientes;
//    }
//
//    public void saveListaClientes(List<Cliente> listaClientes) throws Exception {
//        DomicilioBO db = new DomicilioBO();
//
//        if (listaClientes != null && !listaClientes.isEmpty()) {
//            for (Cliente cliente : listaClientes) {
//                Domicilio domicilio = cliente.getDomicilio();
//                try {
//                    domicilio = db.saveDomicilio(domicilio);
//                    cliente.setDomicilio(domicilio);
//                    dao.save(cliente);
//                } catch (HibernateException ex) {
//                    throw new Exception("Ha ocurrido un problema intentando guardar el Cliente.\nPor favor intente nuevamente mas tarde.");
//                }
//            }
//        }
//    }
//
//    public String getUltimoCliente() throws Exception {
//        List<Cliente> clientes = null;
//        String codigo;
//        try {
//            clientes = dao.getUltimoCliente();
//        } catch (HibernateException ex) {
//            throw new Exception(ex);
//        }
//        if (clientes != null && !clientes.isEmpty()) {
//            Integer co1 = 0;
//            Integer co2;
//            for (Cliente cl : clientes) {
//                co2 = Integer.valueOf(cl.getCodigo());
//                if (co2 > co1) {
//                    co1 = co2;
//                }
//            }
//            co1 += 1;
//            codigo = co1.toString();
//            return codigo;
//        } else {
//            return "1";
//        }
//    }
}
