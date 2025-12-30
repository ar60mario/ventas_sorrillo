package ar.com.gmeventas.entities;

import java.util.Date;

public class Producto {
    private Long id;
    private Integer codigo;
    private ProductoCodigoBarras codigoBarra;
    private String detalle;
    private Double precio;
    private Float impuesto;
    private Double sugerido;
    private Boolean inactivo;
    private Float stock;
    private Float stockMinimo;
    private Rubro rubro;
    private SubRubro subRubro;
    private Double costoP;
    private Double costoI;
    private Boolean auto;
    private Double precio1;
    private Double precio2;
    private Double precio3;
    private Double precio4;
    private Double precio5;
    private Double precio6;
    private Double precio7;
    private Float porcentaje1;
    private Float porcentaje2;
    private Float porcentaje3;
    private Float porcentaje4;
    private Float porcentaje5;
    private Float porcentaje6;
    private Float porcentaje7;
    private Float impuesto2;
    private Date fechaActualizacion;
    private Integer hora;
    private Integer minuto;
    private Boolean enLista;

    public Producto() {
    }

    public Producto(Long id, Integer codigo, String detalle, Double precio, Float impuesto, 
            Double sugerido, Boolean inactivo, Float stock, Float stockMinimo, Rubro rubro, SubRubro subRubro, 
            Double costoP, Double costoI, Boolean auto, Double precio1, Double precio2, Double precio3, 
            Double precio4, Double precio5, Double precio6, Double precio7, Float porcentaje1, Float porcentaje2, 
            Float porcentaje3, Float porcentaje4, Float porcentaje5, Float porcentaje6, Float porcentaje7, 
            Float impuesto2, Date fechaActualizacion, Integer hora, Integer minuto, Boolean enLista,
            ProductoCodigoBarras codigoBarra) {
        this.id = id;
        this.codigo = codigo;
        this.codigoBarra = codigoBarra;
        this.detalle = detalle;
        this.precio = precio;
        this.impuesto = impuesto;
        this.sugerido = sugerido;
        this.inactivo = inactivo;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.rubro = rubro;
        this.subRubro = subRubro;
        this.costoP = costoP;
        this.costoI = costoI;
        this.auto = auto;
        this.precio1 = precio1;
        this.precio2 = precio2;
        this.precio3 = precio3;
        this.precio4 = precio4;
        this.precio5 = precio5;
        this.precio6 = precio6;
        this.precio7 = precio7;
        this.porcentaje1 = porcentaje1;
        this.porcentaje2 = porcentaje2;
        this.porcentaje3 = porcentaje3;
        this.porcentaje4 = porcentaje4;
        this.porcentaje5 = porcentaje5;
        this.porcentaje6 = porcentaje6;
        this.porcentaje7 = porcentaje7;
        this.impuesto2 = impuesto2;
        this.fechaActualizacion = fechaActualizacion;
        this.hora = hora;
        this.minuto = minuto;
        this.enLista = enLista;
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

    public ProductoCodigoBarras getCodigoBarra() {
        return codigoBarra;
    }

    public void setCodigoBarra(ProductoCodigoBarras codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Float getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Float impuesto) {
        this.impuesto = impuesto;
    }

    public Double getSugerido() {
        return sugerido;
    }

    public void setSugerido(Double sugerido) {
        this.sugerido = sugerido;
    }

    public Boolean getInactivo() {
        return inactivo;
    }

    public void setInactivo(Boolean inactivo) {
        this.inactivo = inactivo;
    }

    public Float getStock() {
        return stock;
    }

    public void setStock(Float stock) {
        this.stock = stock;
    }

    public Float getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Float stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public Rubro getRubro() {
        return rubro;
    }

    public void setRubro(Rubro rubro) {
        this.rubro = rubro;
    }

    public SubRubro getSubRubro() {
        return subRubro;
    }

    public void setSubRubro(SubRubro subRubro) {
        this.subRubro = subRubro;
    }

    public Double getCostoP() {
        return costoP;
    }

    public void setCostoP(Double costoP) {
        this.costoP = costoP;
    }

    public Double getCostoI() {
        return costoI;
    }

    public void setCostoI(Double costoI) {
        this.costoI = costoI;
    }

    public Boolean getAuto() {
        return auto;
    }

    public void setAuto(Boolean auto) {
        this.auto = auto;
    }

    public Double getPrecio1() {
        return precio1;
    }

    public void setPrecio1(Double precio1) {
        this.precio1 = precio1;
    }

    public Double getPrecio2() {
        return precio2;
    }

    public void setPrecio2(Double precio2) {
        this.precio2 = precio2;
    }

    public Double getPrecio3() {
        return precio3;
    }

    public void setPrecio3(Double precio3) {
        this.precio3 = precio3;
    }

    public Double getPrecio4() {
        return precio4;
    }

    public void setPrecio4(Double precio4) {
        this.precio4 = precio4;
    }

    public Double getPrecio5() {
        return precio5;
    }

    public void setPrecio5(Double precio5) {
        this.precio5 = precio5;
    }

    public Double getPrecio6() {
        return precio6;
    }

    public void setPrecio6(Double precio6) {
        this.precio6 = precio6;
    }

    public Double getPrecio7() {
        return precio7;
    }

    public void setPrecio7(Double precio7) {
        this.precio7 = precio7;
    }

    public Float getPorcentaje1() {
        return porcentaje1;
    }

    public void setPorcentaje1(Float porcentaje1) {
        this.porcentaje1 = porcentaje1;
    }

    public Float getPorcentaje2() {
        return porcentaje2;
    }

    public void setPorcentaje2(Float porcentaje2) {
        this.porcentaje2 = porcentaje2;
    }

    public Float getPorcentaje3() {
        return porcentaje3;
    }

    public void setPorcentaje3(Float porcentaje3) {
        this.porcentaje3 = porcentaje3;
    }

    public Float getPorcentaje4() {
        return porcentaje4;
    }

    public void setPorcentaje4(Float porcentaje4) {
        this.porcentaje4 = porcentaje4;
    }

    public Float getPorcentaje5() {
        return porcentaje5;
    }

    public void setPorcentaje5(Float porcentaje5) {
        this.porcentaje5 = porcentaje5;
    }

    public Float getPorcentaje6() {
        return porcentaje6;
    }

    public void setPorcentaje6(Float porcentaje6) {
        this.porcentaje6 = porcentaje6;
    }

    public Float getPorcentaje7() {
        return porcentaje7;
    }

    public void setPorcentaje7(Float porcentaje7) {
        this.porcentaje7 = porcentaje7;
    }

    public Float getImpuesto2() {
        return impuesto2;
    }

    public void setImpuesto2(Float impuesto2) {
        this.impuesto2 = impuesto2;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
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

    public Boolean getEnLista() {
        return enLista;
    }

    public void setEnLista(Boolean enLista) {
        this.enLista = enLista;
    }

}