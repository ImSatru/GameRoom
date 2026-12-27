package org.sideichow.gameroomadminapi.dto;

import org.sideichow.gameroomadminapi.model.Administrator;
import org.springframework.stereotype.Service;

import java.util.function.Function;
@Service
public class AdministratorDTOMapper implements Function<Administrator, AdministratorDTO> {
    @Override
    public AdministratorDTO apply(Administrator administrator) {
        return new AdministratorDTO(
                administrator.getId().intValue(),
                administrator.getUsername(),
                administrator.getCedula()
        );
    }
}
