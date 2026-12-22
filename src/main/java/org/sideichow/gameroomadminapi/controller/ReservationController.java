package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.service.ReservationService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/reservations")
@AllArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
}
