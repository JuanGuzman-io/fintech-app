package com.fintech.controller;

import com.fintech.dto.CrearCuentaRequest;
import com.fintech.dto.CuentaDTO;
import com.fintech.service.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    @Autowired
    private CuentaService cuentaService;

    @PostMapping
    public ResponseEntity<CuentaDTO> crearCuenta(@RequestBody CrearCuentaRequest request) {
        CuentaDTO dto = cuentaService.crearCuenta(request.getNombre(), request.getMoneda());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<CuentaDTO>> listarCuentas() {
        List<CuentaDTO> dtos = cuentaService.listarCuentas();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaDTO> buscarPorId(@PathVariable Long id) {
        CuentaDTO dto = cuentaService.buscarPorId(id);
        return ResponseEntity.ok(dto);
    }
}