package ar.com.gmeventas.entities;

import java.util.Date;


public class ProductoStock {
    private Long id;
    private Date fecha;
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer puntoPedido;
    private Integer caja;
    private Integer bulto;
    private Producto producto;


    public ProductoStock() {
    }

    public ProductoStock(Long id, Date fecha, Integer stockActual, Integer stockMinimo, Integer puntoPedido, Integer caja, Integer bulto, Producto producto) {
        this.id = id;
        this.fecha = fecha;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.puntoPedido = puntoPedido;
        this.caja = caja;
        this.bulto = bulto;
        this.producto = producto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public Integer getPuntoPedido() {
        return puntoPedido;
    }

    public void setPuntoPedido(Integer puntoPedido) {
        this.puntoPedido = puntoPedido;
    }

    public Integer getCaja() {
        return caja;
    }

    public void setCaja(Integer caja) {
        this.caja = caja;
    }

    public Integer getBulto() {
        return bulto;
    }

    public void setBulto(Integer bulto) {
        this.bulto = bulto;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
    
}