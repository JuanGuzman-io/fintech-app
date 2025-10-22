package com.fintech.controller;

import com.fintech.domain.Transaccion;
import com.fintech.dto.RegistrarTransaccionRequest;
import com.fintech.dto.TransaccionDTO;
import com.fintech.mapper.Mapper;
import com.fintech.repository.TransaccionRepository;
import com.fintech.service.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @Autowired
    private TransaccionRepository transaccionRepository;

    @PostMapping("/transacciones")
    public ResponseEntity<TransaccionDTO> registrarTransaccion(@RequestBody RegistrarTransaccionRequest request) {
        TransaccionDTO dto = transaccionService.registrarTransaccion(request.getCuentaId(), request.getMonto(), request.getTipo(), request.getDescripcion());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/cuentas/{id}/transacciones")
    public ResponseEntity<List<TransaccionDTO>> listarTransaccionesPorCuenta(@PathVariable Long id) {
        List<Transaccion> transacciones = transaccionRepository.findByCuentaId(id);
        List<TransaccionDTO> dtos = transacciones.stream()
                .map(Mapper::toTransaccionDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}