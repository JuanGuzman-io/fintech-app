package com.fintech.service;

import com.fintech.domain.Cuenta;
import com.fintech.dto.CuentaDTO;
import com.fintech.mapper.Mapper;
import com.fintech.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CuentaService {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransaccionService transaccionService;

    public CuentaDTO crearCuenta(String nombre, String moneda) {
        Cuenta cuenta = Cuenta.builder()
                .nombre(nombre)
                .moneda(moneda)
                .creadaEn(Instant.now())
                .build();
        cuenta = cuentaRepository.save(cuenta);
        return Mapper.toCuentaDTO(cuenta, transaccionService.calcularBalance(cuenta.getId()));
    }

    public List<CuentaDTO> listarCuentas() {
        return cuentaRepository.findAll().stream()
                .map(c -> Mapper.toCuentaDTO(c, transaccionService.calcularBalance(c.getId())))
                .collect(Collectors.toList());
    }

    public CuentaDTO buscarPorId(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta not found"));
        return Mapper.toCuentaDTO(cuenta, transaccionService.calcularBalance(id));
    }
}