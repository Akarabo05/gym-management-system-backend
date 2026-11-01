package rw.ac.auca.gymmanagementsystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.auca.gymmanagementsystem.domain.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, UUID> {

    boolean existsByMembershipNumber(String membershipNumber);

    boolean existsByMembershipNumberAndIdNot(String membershipNumber, UUID id);

    List<Member> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    @Query("SELECT DISTINCT s.member FROM TrainingSession s WHERE s.trainer.id = :trainerId")
    List<Member> findMembersOfTrainer(@Param("trainerId") UUID trainerId);
}

