package org.sideichow.gameroomadminapi.service;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.sideichow.gameroomadminapi.dto.AdministratorDTO;
import org.sideichow.gameroomadminapi.dto.AdministratorDTOMapper;
import org.sideichow.gameroomadminapi.model.Administrator;
import org.sideichow.gameroomadminapi.repository.AdministratorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AdministratorService {
    private final AdministratorRepository administratorRepository;
    private final AdministratorDTOMapper administratorDTOMapper;

    public List<AdministratorDTO> getAllAdministrators() {
        return administratorRepository.findAll()
                .stream()
                .map(administratorDTOMapper)
                .collect(Collectors.toList());
    }

    public AdministratorDTO getAdministratorById(@NonNull Long id){
        return administratorRepository.findById(id)
                .map(administratorDTOMapper)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Administrator not found"
                ));
    }

    public AdministratorDTO createAdministrator(@NonNull Administrator administrator) {
        if (administratorRepository.existsByCedula(administrator.getCedula())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An administrator with this cedula already exists"
            );
        }
        return administratorDTOMapper.apply(administratorRepository.save(administrator));
    }
}
