package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.model.Administrator;
import org.springframework.web.bind.annotation.*;
import org.sideichow.gameroomadminapi.service.*;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/administrators")
public class AdministratorController {
    private final AdministratorService administratorService;

    @GetMapping("/api/administrators/getAll")
    public List<Administrator> getAllAdministrators() {
        return administratorService.getAllAdministrators();
    }
    @PostMapping("/api/administrators/create")
    public Administrator createAdministrator(@RequestBody Administrator administrator) {
        return administratorService.createAdministrator(administrator);
    }
}
