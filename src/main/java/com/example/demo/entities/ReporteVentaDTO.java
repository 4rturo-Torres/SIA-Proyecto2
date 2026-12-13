package com.example.demo.entities;

import java.math.BigDecimal;

public interface ReporteVentaDTO {
    String getNombre();
    BigDecimal getTotalVendido();
    Integer getCantidadVendida();
}