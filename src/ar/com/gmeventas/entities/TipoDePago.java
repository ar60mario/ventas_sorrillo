package ar.com.gmeventas.entities;

/**
 *
 * @author MARIO
 */
public class TipoDePago {
    private Long id;
    private Integer codigo;
    private String detalle;
    private Boolean activo;

    public TipoDePago() {
    }

    public TipoDePago(Long id, Integer codigo, String detalle, Boolean activo) {
        this.id = id;
        this.codigo = codigo;
        this.detalle = detalle;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
    
    
}
