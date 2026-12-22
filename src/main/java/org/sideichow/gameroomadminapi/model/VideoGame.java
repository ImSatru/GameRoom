package org.sideichow.gameroomadminapi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "video_games")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class VideoGame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "copies", nullable = false)
    private int copies;
}
