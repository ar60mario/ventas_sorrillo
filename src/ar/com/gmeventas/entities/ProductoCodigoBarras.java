package ar.com.gmeventas.entities;

public class ProductoCodigoBarras {

    private Long id;
    private Producto producto;
    private Long codigoBarras;

    public ProductoCodigoBarras() {
    }

    public ProductoCodigoBarras(Long id, Producto producto, Long codigoBarras) {
        this.id = id;
        this.producto = producto;
        this.codigoBarras = codigoBarras;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Long getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(Long codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

}
