package org.sideichow.gameroomadminapi.dto;

import org.sideichow.gameroomadminapi.model.Administrator;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class AdministratorRequestDTOMapper implements Function<AdministratorRequestDTO, Administrator> {
    @Override
    public Administrator apply(AdministratorRequestDTO administratorRequestDTO) {
        return new Administrator(
                null,
                administratorRequestDTO.username(),
                administratorRequestDTO.password(),
                administratorRequestDTO.cedula()
        );
    }
}
