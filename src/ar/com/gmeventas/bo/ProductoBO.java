package ar.com.gmeventas.bo;

import ar.com.gmeventas.dao.ProductoDAO;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.Rubro;
import ar.com.gmeventas.entities.SubRubro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;


public class ProductoBO {

    private final ProductoDAO dao = new ProductoDAO();

    public List<Producto> getAllProductos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        List<Producto> losProductos = new ArrayList<Producto>();

        try {
            losProductos = dao.getAll(Producto.class);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;

    }

    public List<Producto> getProductosActivos() throws Exception {
        ProductoDAO dao = new ProductoDAO();
        List<Producto> losProductos = new ArrayList<Producto>();

        try {
            losProductos = dao.getProductosActivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;

    }
    
    public Producto guardarProducto(Producto producto) throws Exception {
        try {
            dao.save(producto);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }

    public Producto getProductoByCodigo(Integer codigo) throws Exception {
        Producto producto = null;
        try {
            producto = dao.getByCodigo(codigo);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }
    
    public Producto getProductoByCodigoC(Integer codigo) throws Exception {
        Producto producto = null;
        try {
            producto = dao.getByCodigoC(codigo);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }
    
    public Producto getProductoByCodigoV(Integer codigo) throws Exception {
        Producto producto = null;
        try {
            producto = dao.getByCodigoV(codigo);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }

    public Producto updateProducto(Producto producto) throws Exception {
        Producto p = null;
        try {
            p = (Producto) dao.update(producto);
        } catch (HibernateException ex) {
            throw new Exception(ex);

        }
        return p;
    }

    public void deleteProducto(Producto producto) throws Exception {
        try {
            dao.delete(producto);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
    }

    public void saveListaProductos(List<Producto> listaProductos) throws Exception {
        if (listaProductos != null && !listaProductos.isEmpty()) {
            for (Producto prod : listaProductos) {
                if (prod.getRubro() == null) {
                    throw new Exception("El RUBRO asociado al Producto " + prod.getRubro().getCodigo() + " no es válido.");
                }
                if (prod.getSubRubro() == null) {
                    throw new Exception("El SUB-RUBRO asociado al Producto " + prod.getSubRubro().getCodigo() + " no es válido.");
                }
                try {
                    dao.save(prod);
                } catch (HibernateException ex) {
                    throw new Exception("Ha ocurrido un problema intentando guardar los PRODUCTOS.\nPor favor intente nuevamente mas tarde.");
                }
            }
        }
    }

    public List<Producto> getProductosByFiltro(String filtro) throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosByFiltro(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public List<Producto> getProductosActivosByFiltro(String filtro) throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosActivosByFiltro(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }
    
    public List<Producto> getProductoSinCodigoBarras(String filtro) throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosSinCodigoBarras(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public List<Producto> getAllProductosOrdByCodigo(String filtro) throws Exception {
        ProductoDAO dao = new ProductoDAO();
        List<Producto> losProductos = new ArrayList<Producto>();

        try {
            losProductos = dao.getAllOrdByCodigo(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;
    }

    public List<Producto> getAllProductosOrdByNombre(String filtro) throws Exception {
        
        List<Producto> losProductos = new ArrayList<>();

        try {
            losProductos = dao.getAllProductosOrdenado(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;
    }

    public List<Producto> getProductosActivosByRubro(Rubro rubro) throws Exception {
        List<Producto> losProductos=null;
        try {
            losProductos = dao.getProductosActivosByRubro(rubro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;
    }
    
    public List<Producto> getProductosActivosByRubroAndSubRubro(Rubro rubro, SubRubro subRubro) throws Exception {
        List<Producto> losProductos=null;
        try {
            losProductos = dao.getProductosActivosByRubroAndSubRubro(rubro, subRubro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;
    }
    
    public List<Producto> getAllProductosOrdByRubro(String filtro) throws Exception {
        List<Producto> losProductos = new ArrayList<>();

        try {
            losProductos = dao.getAllOrdByRubro(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return losProductos;
    }

    public List<Producto> getAllProductosEnCero(String filtro) throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getAllProductosEnCero(filtro);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }

    public List<Producto> getProductosInactivos() throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosInactivos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }
    //
    public List<Producto> getProductosCigarrillos() throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosCigarrillos();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }
    
    public List<Producto> getProductosVarios() throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosVarios();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }
    
    public Producto getProductoByCodigoBarras(Long codigoBarras) throws Exception {
        Producto producto = null;
        try {
            producto = dao.getByCodigoBarras(codigoBarras);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return producto;
    }
    
    public Integer getUltimoCodigo() throws Exception {
        Integer c = null;
        try {
            c = dao.getUltimoCodigo();
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return c;
    }
    
    public List<Producto> getProductosEntreCodigos(Integer de, Integer a) throws Exception {
        List<Producto> productos = null;
        try {
            productos = dao.getProductosEntreCodigos(de, a);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return productos;
    }
    
}
