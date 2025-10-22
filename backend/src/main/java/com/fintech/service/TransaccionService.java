package com.fintech.service;

import com.fintech.domain.Cuenta;
import com.fintech.domain.Transaccion;
import com.fintech.dto.TransaccionDTO;
import com.fintech.mapper.Mapper;
import com.fintech.repository.CuentaRepository;
import com.fintech.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class TransaccionService {

    @Autowired
    private TransaccionRepository transaccionRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private AuditService auditService;

    public TransaccionDTO registrarTransaccion(Long cuentaId, BigDecimal monto, String tipo, String descripcion) {
        // Validate cuenta exists
        Cuenta cuenta = cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta not found"));

        // Validate tipo
        if (!"DEBITO".equals(tipo) && !"CREDITO".equals(tipo)) {
            throw new IllegalArgumentException("Tipo must be DEBITO or CREDITO");
        }

        Transaccion transaccion = Transaccion.builder()
                .cuentaId(cuentaId)
                .monto(monto)
                .tipo(tipo)
                .descripcion(descripcion)
                .fecha(Instant.now())
                .build();

        transaccion = transaccionRepository.save(transaccion);

        // Log audit
        auditService.log("system", "TRANSACCION_CREADA", Map.of("transaccionId", transaccion.getId(), "cuentaId", cuentaId, "monto", monto, "tipo", tipo));

        return Mapper.toTransaccionDTO(transaccion);
    }

    public BigDecimal calcularBalance(Long cuentaId) {
        List<Transaccion> transacciones = transaccionRepository.findByCuentaId(cuentaId);

        BigDecimal creditos = transacciones.stream()
                .filter(t -> "CREDITO".equals(t.getTipo()))
                .map(Transaccion::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal debitos = transacciones.stream()
                .filter(t -> "DEBITO".equals(t.getTipo()))
                .map(Transaccion::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return creditos.subtract(debitos);
    }
}