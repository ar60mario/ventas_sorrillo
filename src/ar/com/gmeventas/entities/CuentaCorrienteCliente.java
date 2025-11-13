package ar.com.gmeventas.entities;

import java.util.Date;

/**
 *
 * @author MARIO
 */
public class CuentaCorrienteCliente {
    private Long id;
    private Date fecha;
    private Double debe;
    private Double haber;
    private Double saldo;
    private Cliente cliente;
    private IvaVentas factura;
    private ComprobanteVenta comprobante;
    private Recibo recibo;
    private String tipoComprobante;

    public CuentaCorrienteCliente() {
    }

    public CuentaCorrienteCliente(Long id, Date fecha, Double debe, Double haber, Double saldo, 
            Cliente cliente, IvaVentas factura, ComprobanteVenta comprobante, 
            Recibo recibo, String tipoComprobante) {
        this.id = id;
        this.fecha = fecha;
        this.debe = debe;
        this.haber = haber;
        this.saldo = saldo;
        this.cliente = cliente;
        this.factura = factura;
        this.comprobante = comprobante;
        this.recibo = recibo;
        this.tipoComprobante = tipoComprobante;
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

    public Double getDebe() {
        return debe;
    }

    public void setDebe(Double debe) {
        this.debe = debe;
    }

    public Double getHaber() {
        return haber;
    }

    public void setHaber(Double haber) {
        this.haber = haber;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public IvaVentas getFactura() {
        return factura;
    }

    public void setFactura(IvaVentas factura) {
        this.factura = factura;
    }

    public ComprobanteVenta getComprobante() {
        return comprobante;
    }

    public void setComprobante(ComprobanteVenta comprobante) {
        this.comprobante = comprobante;
    }

    public Recibo getRecibo() {
        return recibo;
    }

    public void setRecibo(Recibo recibo) {
        this.recibo = recibo;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }
    
}
