package ar.com.gmeventas.entities;

/**
 *
 * @author Mario
 */
public class ConfiguracionTop {
    private Integer id;
    private Integer orderMaximo;
    private Double importeMaximo;

    public ConfiguracionTop() {
    }

    public ConfiguracionTop(Integer id, Integer orderMaximo, Double importeMaximo) {
        this.id = id;
        this.orderMaximo = orderMaximo;
        this.importeMaximo = importeMaximo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrderMaximo() {
        return orderMaximo;
    }

    public void setOrderMaximo(Integer orderMaximo) {
        this.orderMaximo = orderMaximo;
    }

    public Double getImporteMaximo() {
        return importeMaximo;
    }

    public void setImporteMaximo(Double importeMaximo) {
        this.importeMaximo = importeMaximo;
    }
    
}
