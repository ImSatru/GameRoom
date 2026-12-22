package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}
