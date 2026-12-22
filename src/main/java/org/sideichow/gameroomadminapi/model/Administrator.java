package org.sideichow.gameroomadminapi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "administrators")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Administrator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "cedula", nullable = false, unique = true)
    private String cedula;



}
