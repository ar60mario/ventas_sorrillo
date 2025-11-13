package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.ProductoTopDAO;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.ProductoTop;
import ar.com.gmeventas.entities.ProductoTopOrden;
import ar.com.gmeventas.services.ProductoService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import org.hibernate.HibernateException;

/**
 *
 * @author Mario
 */
public class ProductoTopBO {

    private final ProductoTopDAO dao = new ProductoTopDAO();
    private static final Logger logger = Logger.getLogger("ProductoTopBO");

    public void saveProductoTop(ProductoTop producto) throws Exception {
        try {
            dao.save(producto);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
    }

    public ProductoTop updateProductoTop(ProductoTop producto) throws Exception {
        try {
            producto = (ProductoTop) dao.update(producto);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }

    public List<ProductoTop> getAllProductoTopActivos() throws Exception {
        List<ProductoTop> productos = null;
        try {
            productos = dao.getAllProductoTopActivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public List<ProductoTop> getProductosTopActivosNoUsados() throws Exception {
        List<ProductoTop> productos = null;
        try {
            productos = dao.getProductosTopActivosNoUsados();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public List<ProductoTopOrden> getAllProductoTopActivosOrderByDetalle() throws Exception {
        List<ProductoTop> productos = null;
        try {
            productos = dao.getAllProductoTopActivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        List<ProductoTopOrden> prod2 = new ArrayList<>();
        if (productos != null && !productos.isEmpty()) {
            for (ProductoTop pt : productos) {
                ProductoTopOrden pto = new ProductoTopOrden();
                pto.setActivo(pt.getActivo());
                Integer cod = pt.getCodigo();
                Producto pro;
                pro = new ProductoBO().getProductoByCodigo(cod);
//                if (pro.getImpuesto() > 0.0) {
                pto.setCantidad(pt.getCantidad());
                pto.setCodigo(cod);
                pto.setDetalle(pro.getDetalle());
                pto.setOrden(pt.getOrden());
                pto.setStock(pt.getStock());
                pto.setUsado(pt.getUsado());
                prod2.add(pto);
//                }
            }
            Collections.sort(prod2);
        }
        return prod2;
    }

    public List<ProductoTop> getProductoTopCigarrillosActivos() throws Exception {
        List<ProductoTop> productos = null;
        List<ProductoTop> cigarrillos = new ArrayList<>();
        try {
            productos = dao.getAllProductoTopActivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        for (ProductoTop p : productos) {
            Integer cod_x = p.getCodigo();
            Producto pr;
            try {
                pr = new ProductoBO().getProductoByCodigo(cod_x);
            } catch (HibernateException ex) {
                throw new Exception(ex);
            }
            if (pr.getImpuesto() > 0.0) {
                cigarrillos.add(p);
            }
        }
        if (cigarrillos.isEmpty()) {
            return null;
        }
        return cigarrillos;
    }

    public List<ProductoTop> getProductoTopVariosActivos() throws Exception {
        List<ProductoTop> productos = null;
        List<ProductoTop> varios = new ArrayList<>();
        try {
            productos = dao.getAllProductoTopActivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        for (ProductoTop p : productos) {
            Integer cod_x = p.getCodigo();
            Producto pr;
            try {
                pr = new ProductoBO().getProductoByCodigo(cod_x);
            } catch (HibernateException ex) {
                throw new Exception(ex);
            }
            if (pr.getImpuesto() < 0.01) {
                varios.add(p);
            }
        }
        if (varios.isEmpty()) {
            return null;
        }
        return varios;
    }

    public List<ProductoTop> getAllProductoTopInactivos() throws Exception {
        List<ProductoTop> productos = null;
        try {
            productos = dao.getAllProductoTopInactivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public ProductoTop getProductoTopByCodigo(Integer codigo) throws Exception {
        ProductoTop prod = null;
        try {
            prod = dao.getProductoTopByCodigo(codigo);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return prod;
    }

    public ProductoTop getProductoTopByOrder(Integer order) throws Exception {
        ProductoTop prod = null;
        try {
            prod = dao.getProductoTopByOrder(order);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return prod;
    }

    public ProductoTop getProductoTopByOrderC(Integer order) throws Exception {
        ProductoTop prod = null;
        try {
            prod = dao.getProductoTopByOrderC(order);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return prod;
    }
    /*
    
    private final ClienteDAO dao = new ClienteDAO();
    
    private static final Logger logger = Logger.getLogger("ClienteBO");
    
    public List<Cliente> getAllClientes() throws Exception{
        List<Cliente> listClientes = null;
        
        try{
            listClientes = dao.getAll(Cliente.class);			
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return listClientes;
    }

    public Cliente saveCliente(Cliente cliente) throws Exception{
        // Primero guardo la dirección del cliente.
        DomicilioBO domicilioBO = new DomicilioBO();
        Domicilio domicilioCliente = cliente.getDomicilio();
	domicilioCliente = domicilioBO.saveDomicilio(domicilioCliente);
        cliente.setDomicilio(domicilioCliente);
        
        try{
          dao.save(cliente);            
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return cliente;
    }

    public void updateCliente(Cliente cliente) throws Exception {
        
        // Primero guardo la dirección del administrador.
        DomicilioBO domicilioBO = new DomicilioBO();        
        Domicilio domicilioCliente = cliente.getDomicilio();
        domicilioCliente = domicilioBO.updateDomicilio(domicilioCliente);
        cliente.setDomicilio(domicilioCliente);
              
        try{
            cliente = (Cliente) dao.update(cliente);        
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        
    }
    
    public List<Cliente> getClienteByPagina(int paginaActual) throws Exception{
        
        List<Cliente> listadoClientes = null;
        int start = 0;
        if(paginaActual > 1){
            start = ((paginaActual - 1) * Constantes.MAX_RESULTS) + 1;            
        }
        
        try{
            listadoClientes = dao.getAll(Cliente.class, start);
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        
        return listadoClientes;
        
    }

    public int getClientesCount() throws Exception {
        
        int cantidad = 0;
        
        try{
            cantidad = dao.getCount(Cliente.class);
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        
        return cantidad;
        
    }

    public void deleteCliente(Cliente cliente) throws Exception {
        
        try{
          dao.delete(cliente);
          
        }
        catch(HibernateException ex){
           
            throw new Exception (ex);
        }
    }
    
    public Cliente getClienteByCuit(String cuit) throws Exception {
        Cliente cliente = null;
        try{
            cliente = dao.getByCuit(cuit);
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return cliente;
    }
    
    public Cliente getClienteByCodigo(String codigo) throws Exception {
        Cliente cliente = null;
        try{
            cliente = dao.getByCodigo(codigo);
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return cliente;
    }
    
    public List<Cliente> getClientesOrdenado() throws Exception{
        
        List<Cliente> listadoClientes = null;
        try{
            listadoClientes = dao.getAllClientesOrdenado();
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return listadoClientes;
        
    }
    
    public List<Cliente> getClientesByFiltro(String filtro) throws Exception {
        List<Cliente> clientes = null;
        try{
            clientes = dao.getClientesByFiltro(filtro);
        }catch(HibernateException ex){
            throw new Exception(ex);
        }
        return clientes;
    }
    
    public void saveListaClientes(List<Cliente> listaClientes) throws Exception {
        DomicilioBO db = new DomicilioBO();
        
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
