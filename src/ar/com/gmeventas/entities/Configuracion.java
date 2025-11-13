package ar.com.gmeventas.entities;

import java.util.Date;

public class Configuracion {

    private Long id;
    private Float iva;
    private Integer sucursalA;
    private Integer numeroFacturaA;
    private Integer sucursalB;
    private Integer numeroFacturaB;
    private Integer sucursalC;
    private Integer numeroFacturaC;
    private Integer numeroRecibo;
    private Integer numeroPedido;
    private Integer numeroNotaCreditoA;
    private Integer numeroNotaCreditoB;
    private Integer numeroNotaCreditoC;
    private Date ultimaFecha;
    private Integer numeroComprobanteVenta;
    private Long id_iv;

    public Configuracion() {
    }

    public Configuracion(Long id, Float iva, Integer sucursalA, Integer numeroFacturaA, Integer sucursalB, Integer numeroFacturaB, Integer sucursalC, Integer numeroFacturaC, Integer numeroRecibo, Integer numeroPedido, Integer numeroNotaCreditoA, Integer numeroNotaCreditoB, Integer numeroNotaCreditoC, Date ultimaFecha, Integer numeroComprobanteVenta, Long id_iv) {
        this.id = id;
        this.iva = iva;
        this.sucursalA = sucursalA;
        this.numeroFacturaA = numeroFacturaA;
        this.sucursalB = sucursalB;
        this.numeroFacturaB = numeroFacturaB;
        this.sucursalC = sucursalC;
        this.numeroFacturaC = numeroFacturaC;
        this.numeroRecibo = numeroRecibo;
        this.numeroPedido = numeroPedido;
        this.numeroNotaCreditoA = numeroNotaCreditoA;
        this.numeroNotaCreditoB = numeroNotaCreditoB;
        this.numeroNotaCreditoC = numeroNotaCreditoC;
        this.ultimaFecha = ultimaFecha;
        this.numeroComprobanteVenta = numeroComprobanteVenta;
        this.id_iv = id_iv;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Float getIva() {
        return iva;
    }

    public void setIva(Float iva) {
        this.iva = iva;
    }

    public Integer getSucursalA() {
        return sucursalA;
    }

    public void setSucursalA(Integer sucursalA) {
        this.sucursalA = sucursalA;
    }

    public Integer getNumeroFacturaA() {
        return numeroFacturaA;
    }

    public void setNumeroFacturaA(Integer numeroFacturaA) {
        this.numeroFacturaA = numeroFacturaA;
    }

    public Integer getSucursalB() {
        return sucursalB;
    }

    public void setSucursalB(Integer sucursalB) {
        this.sucursalB = sucursalB;
    }

    public Integer getNumeroFacturaB() {
        return numeroFacturaB;
    }

    public void setNumeroFacturaB(Integer numeroFacturaB) {
        this.numeroFacturaB = numeroFacturaB;
    }

    public Integer getSucursalC() {
        return sucursalC;
    }

    public void setSucursalC(Integer sucursalC) {
        this.sucursalC = sucursalC;
    }

    public Integer getNumeroFacturaC() {
        return numeroFacturaC;
    }

    public void setNumeroFacturaC(Integer numeroFacturaC) {
        this.numeroFacturaC = numeroFacturaC;
    }

    public Integer getNumeroRecibo() {
        return numeroRecibo;
    }

    public void setNumeroRecibo(Integer numeroRecibo) {
        this.numeroRecibo = numeroRecibo;
    }

    public Integer getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(Integer numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Integer getNumeroNotaCreditoA() {
        return numeroNotaCreditoA;
    }

    public void setNumeroNotaCreditoA(Integer numeroNotaCreditoA) {
        this.numeroNotaCreditoA = numeroNotaCreditoA;
    }

    public Integer getNumeroNotaCreditoB() {
        return numeroNotaCreditoB;
    }

    public void setNumeroNotaCreditoB(Integer numeroNotaCreditoB) {
        this.numeroNotaCreditoB = numeroNotaCreditoB;
    }

    public Integer getNumeroNotaCreditoC() {
        return numeroNotaCreditoC;
    }

    public void setNumeroNotaCreditoC(Integer numeroNotaCreditoC) {
        this.numeroNotaCreditoC = numeroNotaCreditoC;
    }

    public Date getUltimaFecha() {
        return ultimaFecha;
    }

    public void setUltimaFecha(Date ultimaFecha) {
        this.ultimaFecha = ultimaFecha;
    }

    public Integer getNumeroComprobanteVenta() {
        return numeroComprobanteVenta;
    }

    public void setNumeroComprobanteVenta(Integer numeroComprobanteVenta) {
        this.numeroComprobanteVenta = numeroComprobanteVenta;
    }

    public Long getId_iv() {
        return id_iv;
    }

    public void setId_iv(Long id_iv) {
        this.id_iv = id_iv;
    }
    
}