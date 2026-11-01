package rw.ac.auca.gymmanagementsystem.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.ac.auca.gymmanagementsystem.domain.SessionStatus;
import rw.ac.auca.gymmanagementsystem.domain.TrainingSession;
import rw.ac.auca.gymmanagementsystem.domain.WorkoutLog;
import rw.ac.auca.gymmanagementsystem.repository.TrainingSessionRepository;
import rw.ac.auca.gymmanagementsystem.repository.WorkoutLogRepository;

@Service
public class WorkoutLogService {

    @Autowired
    private WorkoutLogRepository logRepo;

    @Autowired
    private TrainingSessionRepository sessionRepo;

    public String saveWorkoutLog(UUID trainingSessionId, WorkoutLog workoutLog){

        Optional<TrainingSession> found = sessionRepo.findById(trainingSessionId);
        if(found.isEmpty()){
            return "The training session with that id does not exist";
        }
        if(found.get().getStatus() != SessionStatus.FINISHED){
            return "Workout logs are only for FINISHED training sessions";
        }

        workoutLog.setLoggedDate(LocalDate.now());
        workoutLog.setTrainingSession(found.get());
        logRepo.save(workoutLog);
        return "Workout log saved successfully";
    }

    public List<WorkoutLog> getAllWorkoutLogs(){
        return logRepo.findAll();
    }

    public List<WorkoutLog> getWorkoutLogsOfMember(String membershipNumber){
        return logRepo.findWorkoutLogsOfMember(membershipNumber);
    }


    public String deleteWorkoutLog(UUID id){

        if(!logRepo.existsById(id)){
            return "The workout log with that id does not exist";
        }

        logRepo.deleteById(id);
        return "Workout log deleted successfully";
    }
}
