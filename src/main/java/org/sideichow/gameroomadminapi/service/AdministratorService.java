package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.sideichow.gameroomadminapi.model.Administrator;
import org.sideichow.gameroomadminapi.repository.AdministratorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class AdministratorService {
    private final AdministratorRepository administratorRepository;

    public List<Administrator> getAllAdministrators() {
        return administratorRepository.findAll();
    }

    public Administrator createAdministrator(@NonNull Administrator administrator) {
        if (administratorRepository.existsByCedula(administrator.getCedula())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An administrator with this cedula already exists"
            );
        }
        return administratorRepository.save(administrator);
    }
}
