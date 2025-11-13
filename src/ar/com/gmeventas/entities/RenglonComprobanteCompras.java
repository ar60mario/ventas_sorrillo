/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.entities;

/**
 *
 * @author Mario
 */
public class RenglonComprobanteCompras {
    private Long id;
    private ComprobanteCompras comprobante;
    private Producto producto;
    private Float cantidad;
    private Double gravado;
    private Double impuesto;
    private Double iva;
    private Double total;

    public RenglonComprobanteCompras() {
    }

    public RenglonComprobanteCompras(Long id, ComprobanteCompras comprobante, Producto producto, Float cantidad, Double gravado, Double impuesto, Double iva, Double total) {
        this.id = id;
        this.comprobante = comprobante;
        this.producto = producto;
        this.cantidad = cantidad;
        this.gravado = gravado;
        this.impuesto = impuesto;
        this.iva = iva;
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ComprobanteCompras getComprobante() {
        return comprobante;
    }

    public void setComprobante(ComprobanteCompras comprobante) {
        this.comprobante = comprobante;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Float getCantidad() {
        return cantidad;
    }

    public void setCantidad(Float cantidad) {
        this.cantidad = cantidad;
    }

    public Double getGravado() {
        return gravado;
    }

    public void setGravado(Double gravado) {
        this.gravado = gravado;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }

    public Double getIva() {
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
    
}
