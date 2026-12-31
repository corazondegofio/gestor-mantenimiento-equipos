package com.mantenimiento.modelo;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "repuesto")
public class Repuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id autoincremental de MariaDB
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String referencia;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false)
    private Integer stock = 0;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario = BigDecimal.ZERO; // Los tipos binarios en coma flotante arrastran errores de redondeo. BigDecimal junto con precision = 10, scale = 2 encaja exacto con DECIMAL(10,2) de MariaDB.

    public Repuesto() {
    }

    public Repuesto(String referencia, String nombre, Integer stock, BigDecimal precioUnitario) {
        this.referencia = referencia;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }

    public Long getId() {
        return id;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    @Override
    public String toString() {
        return "Repuesto{" +
                "id=" + id +
                ", referencia='" + referencia + '\'' +
                ", nombre='" + nombre + '\'' +
                ", stock=" + stock +
                ", precioUnitario=" + precioUnitario +
                '}';
    }
}