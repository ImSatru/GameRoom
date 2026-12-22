package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
