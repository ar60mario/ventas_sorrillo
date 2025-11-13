/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package ar.com.gmeventas.entities;

/**
 *
 * @author Mar y Mar Informatica
 */
public class RenglonFc {
    private Long id;
    private Integer itemNro;
    private Producto producto;
    private Double gravado;
    private Double noGravado;
    private Float cantidad;
    private Double exento;
    private Double impuesto;
    private Double descuento;
    private Double iva;
    private Double total;
    private Factura factura;
    private Double sugerido;
    private Boolean anulado;
    private Double costoG;
    private Double costoI;

    public RenglonFc() {
    }

    public RenglonFc(Long id, Integer itemNro, Producto producto, Double gravado, Double noGravado, Float cantidad, Double exento, Double impuesto, Double descuento, Double iva, Double total, Factura factura, Double sugerido, Boolean anulado, Double costoG, Double costoI) {
        this.id = id;
        this.itemNro = itemNro;
        this.producto = producto;
        this.gravado = gravado;
        this.noGravado = noGravado;
        this.cantidad = cantidad;
        this.exento = exento;
        this.impuesto = impuesto;
        this.descuento = descuento;
        this.iva = iva;
        this.total = total;
        this.factura = factura;
        this.sugerido = sugerido;
        this.anulado = anulado;
        this.costoG = costoG;
        this.costoI = costoI;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getItemNro() {
        return itemNro;
    }

    public void setItemNro(Integer itemNro) {
        this.itemNro = itemNro;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Double getGravado() {
        return gravado;
    }

    public void setGravado(Double gravado) {
        this.gravado = gravado;
    }

    public Double getNoGravado() {
        return noGravado;
    }

    public void setNoGravado(Double noGravado) {
        this.noGravado = noGravado;
    }

    public Float getCantidad() {
        return cantidad;
    }

    public void setCantidad(Float cantidad) {
        this.cantidad = cantidad;
    }

    public Double getExento() {
        return exento;
    }

    public void setExento(Double exento) {
        this.exento = exento;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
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

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public Double getSugerido() {
        return sugerido;
    }

    public void setSugerido(Double sugerido) {
        this.sugerido = sugerido;
    }

    public Boolean getAnulado() {
        return anulado;
    }

    public void setAnulado(Boolean anulado) {
        this.anulado = anulado;
    }

    public Double getCostoG() {
        return costoG;
    }

    public void setCostoG(Double costoG) {
        this.costoG = costoG;
    }

    public Double getCostoI() {
        return costoI;
    }

    public void setCostoI(Double costoI) {
        this.costoI = costoI;
    }
    
}