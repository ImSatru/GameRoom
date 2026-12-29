package org.sideichow.gameroomadminapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.dto.AdministratorDTO;
import org.sideichow.gameroomadminapi.dto.AdministratorRequestDTO;
import org.springframework.web.bind.annotation.*;
import org.sideichow.gameroomadminapi.service.AdministratorService;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/administrators")
public class AdministratorController {
    private final AdministratorService administratorService;

    @GetMapping("/getAll")
    public List<AdministratorDTO> getAllAdministrators() {
        return administratorService.getAllAdministrators();
    }

    @GetMapping("/search/{id}")
    public AdministratorDTO getAdministratorById(@PathVariable Long id){
        return administratorService.getAdministratorById(id);
    }

    @PostMapping("/create")
    public AdministratorDTO createAdministrator(@Valid @RequestBody AdministratorRequestDTO request) {
        return administratorService.createAdministrator(request);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAdministrator(@PathVariable Long id){
        administratorService.deleteAdministrator(id);

    }
}
