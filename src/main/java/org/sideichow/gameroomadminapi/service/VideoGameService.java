package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.repository.VideoGameRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class VideoGameService {
    private final VideoGameRepository videoGameRepository;
}
