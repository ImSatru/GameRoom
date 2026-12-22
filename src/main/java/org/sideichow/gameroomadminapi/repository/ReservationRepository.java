package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
