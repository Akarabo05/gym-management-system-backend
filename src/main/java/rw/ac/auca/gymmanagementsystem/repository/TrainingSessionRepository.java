package rw.ac.auca.gymmanagementsystem.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.SessionStatus;
import rw.ac.auca.gymmanagementsystem.domain.TrainingSession;

@Repository
public interface TrainingSessionRepository extends JpaRepository<TrainingSession, UUID> {

    List<TrainingSession> findByStatusOrderBySessionDateAsc(SessionStatus status);

    List<TrainingSession> findBySessionDateBetweenOrderBySessionDateAsc(LocalDate start, LocalDate end);

    boolean existsByTrainerIdAndSessionDateAndStatusNot(UUID trainerId, LocalDate sessionDate, SessionStatus status);

    boolean existsByMemberId(UUID memberId);
    boolean existsByTrainerId(UUID trainerId);

    @Query("SELECT s.status, COUNT(s) FROM TrainingSession s GROUP BY s.status")
    List<Object[]> countSessionsByStatus();

    @Modifying
    @Query("UPDATE TrainingSession s SET s.status = :missed " +
            "WHERE s.trainer.id = :trainerId AND s.sessionDate = :date AND s.status <> :finished")
    int cancelDay(@Param("trainerId") UUID trainerId,
                  @Param("date") LocalDate date,
                  @Param("missed") SessionStatus missed,
                  @Param("finished") SessionStatus finished);

    long countBySessionDate(LocalDate sessionDate);
    long countByStatus(SessionStatus status);
}