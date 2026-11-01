package rw.ac.auca.gymmanagementsystem.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.ac.auca.gymmanagementsystem.domain.SessionStatus;
import rw.ac.auca.gymmanagementsystem.repository.MemberRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainerRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingSessionRepository;
import rw.ac.auca.gymmanagementsystem.repository.WorkoutLogRepository;

@Service
public class DashboardService {

    @Autowired
    private MemberRepository memRepo;

    @Autowired
    private TrainerRepository trainRepo;

    @Autowired
    private TrainingZoneService zoneServ;

    @Autowired
    private TrainingSessionRepository sessionRepo;

    @Autowired
    private WorkoutLogRepository logRepo;

    public Map<String, Long> getSummary(){

        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("members", memRepo.count());
        summary.put("trainers", trainRepo.count());
        summary.put("freeTrainingZones", (long) zoneServ.getFreeTrainingZones().size());   // reuses C2
        summary.put("sessionsToday", sessionRepo.countBySessionDate(LocalDate.now()));
        summary.put("booked", sessionRepo.countByStatus(SessionStatus.BOOKED));
        summary.put("workoutLogs", logRepo.count());

        return summary;
    }
}