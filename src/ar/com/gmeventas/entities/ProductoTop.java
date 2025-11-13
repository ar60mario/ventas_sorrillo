package ar.com.gmeventas.entities;

/**
 *
 * @author Mario
 */
public class ProductoTop {
    private Long id;
    private Integer codigo;
    private Boolean activo;
    private Boolean usado;
    private Integer orden;
    private Integer cantidad;
    private Float stock;

    public ProductoTop() {
    }

    public ProductoTop(Long id, Integer codigo, Boolean activo, Boolean usado, Integer orden, Integer cantidad, Float stock) {
        this.id = id;
        this.codigo = codigo;
        this.activo = activo;
        this.usado = usado;
        this.orden = orden;
        this.cantidad = cantidad;
        this.stock = stock;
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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getUsado() {
        return usado;
    }

    public void setUsado(Boolean usado) {
        this.usado = usado;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Float getStock() {
        return stock;
    }

    public void setStock(Float stock) {
        this.stock = stock;
    }
}