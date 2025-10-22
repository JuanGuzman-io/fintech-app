package com.fintech.mapper;

import com.fintech.domain.Cuenta;
import com.fintech.domain.Transaccion;
import com.fintech.dto.CuentaDTO;
import com.fintech.dto.TransaccionDTO;

import java.math.BigDecimal;

public class Mapper {

    public static CuentaDTO toCuentaDTO(Cuenta cuenta, BigDecimal balance) {
        return new CuentaDTO(cuenta.getId(), cuenta.getNombre(), cuenta.getMoneda(), cuenta.getCreadaEn(), balance);
    }

    public static TransaccionDTO toTransaccionDTO(Transaccion transaccion) {
        return new TransaccionDTO(transaccion.getId(), transaccion.getCuentaId(), transaccion.getMonto(), transaccion.getTipo(), transaccion.getDescripcion(), transaccion.getFecha());
    }
}