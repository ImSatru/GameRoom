package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdministratorRepository extends JpaRepository<Administrator, Long> {
    boolean existsByCedula(String cedula);
}
