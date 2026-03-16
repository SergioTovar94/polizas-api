package com.polizas.polizas_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.polizas.polizas_api.entity.TipoRiesgo;
import java.util.UUID;

public interface TipoRiesgoRepository extends JpaRepository<TipoRiesgo, UUID> {

}
