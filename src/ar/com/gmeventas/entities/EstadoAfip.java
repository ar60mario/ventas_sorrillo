/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ar.com.gmeventas.entities;

import java.util.Date;

/**
 *
 * @author argia
 */
public class EstadoAfip {
    private Long id;
    private String estado;
    private Integer numeroFactura;
    private Date fechaVtoCae;
    private Long cae;

    public EstadoAfip() {
    }

    public EstadoAfip(Long id, String estado, Integer numeroFactura, Date fechaVtoCae, Long cae) {
        this.id = id;
        this.estado = estado;
        this.numeroFactura = numeroFactura;
        this.fechaVtoCae = fechaVtoCae;
        this.cae = cae;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(Integer numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Date getFechaVtoCae() {
        return fechaVtoCae;
    }

    public void setFechaVtoCae(Date fechaVtoCae) {
        this.fechaVtoCae = fechaVtoCae;
    }

    public Long getCae() {
        return cae;
    }

    public void setCae(Long cae) {
        this.cae = cae;
    }
    
}
