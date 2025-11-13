/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.entities;

import java.util.Date;

/**
 *
 * @author Mario
 */
public class ComprobanteCompras {
    private Long id;
    private Proveedor proveedor;
    private Date fecha;
    private String letraNumero;
    private Double gravado;
    private Double impuesto;
    private Double iva;
    private Double otros;
    private Double total;

    public ComprobanteCompras() {
    }    

    public ComprobanteCompras(Long id, Proveedor proveedor, Date fecha, String letraNumero, Double gravado, Double impuesto, Double iva, Double otros, Double total) {
        this.id = id;
        this.proveedor = proveedor;
        this.fecha = fecha;
        this.letraNumero = letraNumero;
        this.gravado = gravado;
        this.impuesto = impuesto;
        this.iva = iva;
        this.otros = otros;
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getLetraNumero() {
        return letraNumero;
    }

    public void setLetraNumero(String letraNumero) {
        this.letraNumero = letraNumero;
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

    public Double getOtros() {
        return otros;
    }

    public void setOtros(Double otros) {
        this.otros = otros;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
    
}
