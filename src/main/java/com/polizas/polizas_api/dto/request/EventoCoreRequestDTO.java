package com.polizas.polizas_api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EventoCoreRequestDTO {

    private String evento;
    private Long polizaId;

}
