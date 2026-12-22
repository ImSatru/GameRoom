package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.repository.ReportRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;
}
