package com.fintech.service;

import com.fintech.domain.Cuenta;
import com.fintech.domain.Transaccion;
import com.fintech.repository.CuentaRepository;
import com.fintech.repository.TransaccionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
public class TransaccionServiceTest {

    @Autowired
    private TransaccionService transaccionService;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransaccionRepository transaccionRepository;

    @MockBean
    private AuditService auditService;

    @Test
    public void testCalcularBalance() {
        // Create cuenta
        Cuenta cuenta = Cuenta.builder()
                .nombre("Test Account")
                .moneda("USD")
                .creadaEn(Instant.now())
                .build();
        cuenta = cuentaRepository.save(cuenta);

        // Add transactions
        Transaccion credito = Transaccion.builder()
                .cuentaId(cuenta.getId())
                .monto(BigDecimal.valueOf(100))
                .tipo("CREDITO")
                .descripcion("Deposit")
                .fecha(Instant.now())
                .build();
        Transaccion debito = Transaccion.builder()
                .cuentaId(cuenta.getId())
                .monto(BigDecimal.valueOf(50))
                .tipo("DEBITO")
                .descripcion("Withdrawal")
                .fecha(Instant.now())
                .build();

        transaccionRepository.save(credito);
        transaccionRepository.save(debito);

        BigDecimal balance = transaccionService.calcularBalance(cuenta.getId());

        assertEquals(BigDecimal.valueOf(50), balance);
    }
}