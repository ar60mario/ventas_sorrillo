package ar.com.gmeventas.entities;

import java.util.Date;


public class Recibo {
    private Long id;
    private Date fecha;
    private Integer numero;
    private Double importe;
    private Double importe1;
    private Double importe2;
    private Double importe3;
    private Cliente cliente;
    private TipoDePago tipoDePago;
    private TipoDePago tipoDePago1;
    private TipoDePago tipoDePago2;
    private TipoDePago tipoDePago3;

    public Recibo() {
    }

    public Recibo(Long id, Date fecha, Integer numero, Double importe, Double importe1, Double importe2, Double importe3, Cliente cliente, TipoDePago tipoDePago, TipoDePago tipoDePago1, TipoDePago tipoDePago2, TipoDePago tipoDePago3) {
        this.id = id;
        this.fecha = fecha;
        this.numero = numero;
        this.importe = importe;
        this.importe1 = importe1;
        this.importe2 = importe2;
        this.importe3 = importe3;
        this.cliente = cliente;
        this.tipoDePago = tipoDePago;
        this.tipoDePago1 = tipoDePago1;
        this.tipoDePago2 = tipoDePago2;
        this.tipoDePago3 = tipoDePago3;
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

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public Double getImporte1() {
        return importe1;
    }

    public void setImporte1(Double importe1) {
        this.importe1 = importe1;
    }

    public Double getImporte2() {
        return importe2;
    }

    public void setImporte2(Double importe2) {
        this.importe2 = importe2;
    }

    public Double getImporte3() {
        return importe3;
    }

    public void setImporte3(Double importe3) {
        this.importe3 = importe3;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public TipoDePago getTipoDePago() {
        return tipoDePago;
    }

    public void setTipoDePago(TipoDePago tipoDePago) {
        this.tipoDePago = tipoDePago;
    }

    public TipoDePago getTipoDePago1() {
        return tipoDePago1;
    }

    public void setTipoDePago1(TipoDePago tipoDePago1) {
        this.tipoDePago1 = tipoDePago1;
    }

    public TipoDePago getTipoDePago2() {
        return tipoDePago2;
    }

    public void setTipoDePago2(TipoDePago tipoDePago2) {
        this.tipoDePago2 = tipoDePago2;
    }

    public TipoDePago getTipoDePago3() {
        return tipoDePago3;
    }

    public void setTipoDePago3(TipoDePago tipoDePago3) {
        this.tipoDePago3 = tipoDePago3;
    }

}