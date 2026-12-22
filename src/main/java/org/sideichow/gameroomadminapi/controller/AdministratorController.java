package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.sideichow.gameroomadminapi.service.*;

@RestController
@AllArgsConstructor
@RequestMapping("api/administrators")
public class AdministratorController {
    private final AdministratorService administratorService;
}
