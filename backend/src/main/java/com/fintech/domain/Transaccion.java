package com.fintech.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cuentaId;

    @DecimalMin(value = "0.01", message = "Monto must be greater than 0")
    private BigDecimal monto;

    @Pattern(regexp = "DEBITO|CREDITO", message = "Tipo must be DEBITO or CREDITO")
    private String tipo;

    private String descripcion;

    private Instant fecha;
}