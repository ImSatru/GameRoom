package org.sideichow.gameroomadminapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.sideichow.gameroomadminapi.model.enums.GameType;

@Entity
@Table(name = "games", uniqueConstraints = @UniqueConstraint(columnNames = {"category", "number"}))
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "number", nullable = false)
    private Integer number;

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private GameType category;

    @Column(name = "active", nullable = false)
    private Boolean active;

    @OneToOne
    @JoinColumn(name = "videogame_id")
    private VideoGame videoGame;

    @OneToOne(mappedBy = "game")
    @JsonIgnore
    @ToString.Exclude
    private Reservation reservation;



}