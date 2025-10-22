package com.fintech.service;

import com.fintech.domain.AuditLog;
import com.fintech.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public void log(String actor, String accion, Object data) {
        AuditLog auditLog = AuditLog.builder()
                .actor(actor)
                .accion(accion)
                .data(Map.of("data", data))
                .timestamp(Instant.now())
                .build();
        auditLogRepository.save(auditLog);
    }
}