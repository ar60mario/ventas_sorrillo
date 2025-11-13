/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.entities;

/**
 *
 * @author argia
 */
public class TitularCuit {
    private Long id;
    private String cuit;
    private String iibb;
    private String fechaIncioActividades;
    private String razonSocial;
    private Integer putoVenta;
    private Integer categAfip;
    private String calleNro;
    private String localidad;
    private String codigoPostal;
    private String provincia;
    private String crt;
    private String key;

    public TitularCuit() {
    }

    public TitularCuit(Long id, String cuit, String iibb, String fechaIncioActividades, String razonSocial, Integer putoVenta, Integer categAfip, String calleNro, String localidad, String codigoPostal, String provincia, String crt, String key) {
        this.id = id;
        this.cuit = cuit;
        this.iibb = iibb;
        this.fechaIncioActividades = fechaIncioActividades;
        this.razonSocial = razonSocial;
        this.putoVenta = putoVenta;
        this.categAfip = categAfip;
        this.calleNro = calleNro;
        this.localidad = localidad;
        this.codigoPostal = codigoPostal;
        this.provincia = provincia;
        this.crt = crt;
        this.key = key;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getIibb() {
        return iibb;
    }

    public void setIibb(String iibb) {
        this.iibb = iibb;
    }

    public String getFechaIncioActividades() {
        return fechaIncioActividades;
    }

    public void setFechaIncioActividades(String fechaIncioActividades) {
        this.fechaIncioActividades = fechaIncioActividades;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Integer getPutoVenta() {
        return putoVenta;
    }

    public void setPutoVenta(Integer putoVenta) {
        this.putoVenta = putoVenta;
    }

    public Integer getCategAfip() {
        return categAfip;
    }

    public void setCategAfip(Integer categAfip) {
        this.categAfip = categAfip;
    }

    public String getCalleNro() {
        return calleNro;
    }

    public void setCalleNro(String calleNro) {
        this.calleNro = calleNro;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCrt() {
        return crt;
    }

    public void setCrt(String crt) {
        this.crt = crt;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
    
}