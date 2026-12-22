package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.repository.AdministratorRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdministratorService {
    private final AdministratorRepository administratorRepository;
}
