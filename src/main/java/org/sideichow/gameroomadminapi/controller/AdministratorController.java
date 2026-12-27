package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.dto.AdministratorDTO;
import org.sideichow.gameroomadminapi.model.Administrator;
import org.springframework.web.bind.annotation.*;
import org.sideichow.gameroomadminapi.service.*;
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
    public AdministratorDTO createAdministrator(@RequestBody Administrator administrator) {
        return administratorService.createAdministrator(administrator);
    }
}
