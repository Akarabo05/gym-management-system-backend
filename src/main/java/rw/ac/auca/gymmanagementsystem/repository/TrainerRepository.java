package rw.ac.auca.gymmanagementsystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.Trainer;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, UUID> {

    boolean existsByTrainingZoneId(UUID trainingZoneId);

    boolean existsByTrainingZoneIdAndIdNot(UUID trainingZoneId, UUID id);


    @Query("SELECT DISTINCT t FROM Trainer t JOIN t.disciplines d WHERE LOWER(d.name) = LOWER(:name)")
    List<Trainer> findTrainersByDiscipline(@Param("name") String name);
}


