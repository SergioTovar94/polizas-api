package com.polizas.polizas_api.repository;

import com.polizas.polizas_api.entity.Riesgo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RiesgoRepository extends JpaRepository<Riesgo, UUID> {
    List<Riesgo> findByPolizaId(UUID polizaId);
}
