package rw.ac.auca.gymmanagementsystem.repository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.TrainingZone;

@Repository
public interface TrainingZoneRepository extends JpaRepository<TrainingZone, UUID> {


    Optional<TrainingZone> findByZoneNumber(int zoneNumber);


    @Query("SELECT z FROM TrainingZone z " +
            "WHERE NOT EXISTS (SELECT t FROM Trainer t WHERE t.trainingZone = z) " +
            "ORDER BY z.zoneNumber ASC")
    List<TrainingZone> findFreeTrainingZones();
}