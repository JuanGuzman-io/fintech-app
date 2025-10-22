package com.fintech.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarTransaccionRequest {
    private Long cuentaId;
    private BigDecimal monto;
    private String tipo;
    private String descripcion;
}