package org.sideichow.gameroomadminapi.service;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.sideichow.gameroomadminapi.dto.AdministratorDTO;
import org.sideichow.gameroomadminapi.dto.AdministratorDTOMapper;
import org.sideichow.gameroomadminapi.dto.AdministratorRequestDTO;
import org.sideichow.gameroomadminapi.dto.AdministratorRequestDTOMapper;
import org.sideichow.gameroomadminapi.exception.ResourceConflictException;
import org.sideichow.gameroomadminapi.exception.ResourceNotFoundException;
import org.sideichow.gameroomadminapi.model.Administrator;
import org.sideichow.gameroomadminapi.repository.AdministratorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AdministratorService {
    private final AdministratorRepository administratorRepository;
    private final AdministratorDTOMapper administratorDTOMapper;
    private final AdministratorRequestDTOMapper administratorRequestDTOMapper;

    public List<AdministratorDTO> getAllAdministrators() {
        return administratorRepository.findAll()
                .stream()
                .map(administratorDTOMapper)
                .collect(Collectors.toList());
    }

    public AdministratorDTO getAdministratorById(@NonNull Long id){
        return administratorRepository.findById(id)
                .map(administratorDTOMapper)
                .orElseThrow(() -> new ResourceNotFoundException("Administrator with id " + id + " not found"));
    }

    public AdministratorDTO createAdministrator(@NonNull AdministratorRequestDTO request) {
        if (administratorRepository.existsByCedula(request.cedula())) {
            throw new ResourceConflictException("This administrator with cedula " + request.cedula() + " already exists"
            );
        }
        Administrator administrator = administratorRequestDTOMapper.apply(request);
        return administratorDTOMapper.apply(administratorRepository.save(administrator));
    }

    public void deleteAdministrator(@NonNull Long id) {
        if (!administratorRepository.existsById(id)){
            throw new ResourceNotFoundException("This administrator with id " + id + " does not exist");
        }
        administratorRepository.deleteById(id);
    }
}
