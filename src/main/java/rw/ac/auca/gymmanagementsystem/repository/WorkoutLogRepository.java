package rw.ac.auca.gymmanagementsystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.TrainingSession;
import rw.ac.auca.gymmanagementsystem.domain.WorkoutLog;

@Repository
public interface WorkoutLogRepository extends JpaRepository<WorkoutLog, UUID> {

    boolean existsByTrainingSession(TrainingSession trainingSession);


    @Query("SELECT w FROM WorkoutLog w " +
            "WHERE w.trainingSession.member.membershipNumber = :membershipNumber " +
            "ORDER BY w.loggedDate DESC")
    List<WorkoutLog> findWorkoutLogsOfMember(@Param("membershipNumber") String membershipNumber);
}
