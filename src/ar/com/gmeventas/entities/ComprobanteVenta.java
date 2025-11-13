package ar.com.gmeventas.entities;

import java.util.Date;

/**
 *
 * @author MARIO
 */
public class ComprobanteVenta {
    private Long id;
    private Date fecha;
    private String letra;
    private Integer numeroSucursal;
    private Integer numeroFactura;
    private Cliente cliente;
    private Double gravado;
    private Double exento;
    private Double noGravado;
    private Double impuesto;
    private Double iva;
    private Double total;
    private Double descuentoGlobal;
    private Date fechaCae;
    private Long cae;
    private String letraReferencia;
    private Integer numeroSucursalReferencia;
    private Integer numeroFacturaReferencia;
    private Integer tipoDoc;
    private Integer hora;
    private Integer minuto;

    public ComprobanteVenta() {
    }

    public ComprobanteVenta(Long id, Date fecha, String letra, Integer numeroSucursal, Integer numeroFactura, 
            Cliente cliente, Double gravado, Double exento, Double noGravado, Double impuesto, Double iva, 
            Double total, Double descuentoGlobal, Date fechaCae, Long cae, String letraReferencia, 
            Integer numeroSucursalReferencia, Integer numeroFacturaReferencia, Integer tipoDoc, Integer hora,
            Integer minuto) {
        this.id = id;
        this.fecha = fecha;
        this.letra = letra;
        this.numeroSucursal = numeroSucursal;
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.gravado = gravado;
        this.exento = exento;
        this.noGravado = noGravado;
        this.impuesto = impuesto;
        this.iva = iva;
        this.total = total;
        this.descuentoGlobal = descuentoGlobal;
        this.fechaCae = fechaCae;
        this.cae = cae;
        this.letraReferencia = letraReferencia;
        this.numeroSucursalReferencia = numeroSucursalReferencia;
        this.numeroFacturaReferencia = numeroFacturaReferencia;
        this.tipoDoc = tipoDoc;
        this.hora = hora;
        this.minuto = minuto;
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

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public Integer getNumeroSucursal() {
        return numeroSucursal;
    }

    public void setNumeroSucursal(Integer numeroSucursal) {
        this.numeroSucursal = numeroSucursal;
    }

    public Integer getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(Integer numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Double getGravado() {
        return gravado;
    }

    public void setGravado(Double gravado) {
        this.gravado = gravado;
    }

    public Double getExento() {
        return exento;
    }

    public void setExento(Double exento) {
        this.exento = exento;
    }

    public Double getNoGravado() {
        return noGravado;
    }

    public void setNoGravado(Double noGravado) {
        this.noGravado = noGravado;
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

    public Double getDescuentoGlobal() {
        return descuentoGlobal;
    }

    public void setDescuentoGlobal(Double descuentoGlobal) {
        this.descuentoGlobal = descuentoGlobal;
    }

    public Date getFechaCae() {
        return fechaCae;
    }

    public void setFechaCae(Date fechaCae) {
        this.fechaCae = fechaCae;
    }

    public Long getCae() {
        return cae;
    }

    public void setCae(Long cae) {
        this.cae = cae;
    }

    public String getLetraReferencia() {
        return letraReferencia;
    }

    public void setLetraReferencia(String letraReferencia) {
        this.letraReferencia = letraReferencia;
    }

    public Integer getNumeroSucursalReferencia() {
        return numeroSucursalReferencia;
    }

    public void setNumeroSucursalReferencia(Integer numeroSucursalReferencia) {
        this.numeroSucursalReferencia = numeroSucursalReferencia;
    }

    public Integer getNumeroFacturaReferencia() {
        return numeroFacturaReferencia;
    }

    public void setNumeroFacturaReferencia(Integer numeroFacturaReferencia) {
        this.numeroFacturaReferencia = numeroFacturaReferencia;
    }

    public Integer getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(Integer tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public Integer getHora() {
        return hora;
    }

    public void setHora(Integer hora) {
        this.hora = hora;
    }

    public Integer getMinuto() {
        return minuto;
    }

    public void setMinuto(Integer minuto) {
        this.minuto = minuto;
    }
    
}
