package org.sideichow.gameroomadminapi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fullname", nullable = false)
    private String name;

    @Column(name = "cedula", nullable = false, unique = true)
    private String cedula;

    @Column(name = "faculty", nullable = false)
    private String faculty;

}
