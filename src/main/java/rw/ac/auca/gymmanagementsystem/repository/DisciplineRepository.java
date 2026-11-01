package rw.ac.auca.gymmanagementsystem.repository;


import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.Discipline;

@Repository
public interface DisciplineRepository extends JpaRepository<Discipline, UUID> {
    @Query("SELECT d FROM Discipline d WHERE d.trainers IS EMPTY")
    List<Discipline> findUnusedDisciplines();
}