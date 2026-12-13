package rw.ac.auca.gymmanagementsystem.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rw.ac.auca.gymmanagementsystem.domain.SessionStatus;
import rw.ac.auca.gymmanagementsystem.domain.TrainingSession;
import rw.ac.auca.gymmanagementsystem.repository.MemberRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainerRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingSessionRepository;
import rw.ac.auca.gymmanagementsystem.repository.WorkoutLogRepository;

@Service
public class TrainingSessionService {

    @Autowired
    private TrainingSessionRepository sessionRepo;

    @Autowired
    private MemberRepository memRepo;

    @Autowired
    private TrainerRepository trainRepo;

    @Autowired
    private WorkoutLogRepository logRepo;

    private String checkMemberAndTrainer(TrainingSession session){

        if(session.getMember() == null || session.getMember().getId() == null){
            return "Member is required";
        }
        if(!memRepo.existsById(session.getMember().getId())){
            return "The member with that id does not exist";
        }

        if(session.getTrainer() == null || session.getTrainer().getId() == null){
            return "Trainer is required";
        }
        if(!trainRepo.existsById(session.getTrainer().getId())){
            return "The trainer with that id does not exist";
        }

        return null;
    }

    public String saveTrainingSession(TrainingSession session){

        if(session.getSessionDate() == null){
            return "Training session date is required";
        }
        if(session.getSessionDate().isBefore(LocalDate.now())){
            return "Training session date cannot be in the past";
        }

        String problem = checkMemberAndTrainer(session);
        if(problem != null){
            return problem;
        }

        if(sessionRepo.existsByTrainerIdAndSessionDateAndStatusNot(
                session.getTrainer().getId(), session.getSessionDate(), SessionStatus.MISSED)){
            return "Trainer already has a session on that date";
        }

        session.setMember(memRepo.findById(session.getMember().getId()).get());
        session.setTrainer(trainRepo.findById(session.getTrainer().getId()).get());
        session.setStatus(SessionStatus.BOOKED);
        sessionRepo.save(session);
        return "Training session saved successfully";
    }
    public List<TrainingSession> getAllTrainingSessions(){
        return sessionRepo.findAll();
    }

    public TrainingSession getTrainingSessionById(UUID id){
        return sessionRepo.findById(id).orElse(null);
    }

    public String updateTrainingSession(UUID id, TrainingSession session){

        Optional<TrainingSession> found = sessionRepo.findById(id);
        if(found.isEmpty()){
            return "The training session with that id does not exist";
        }

        String problem = checkMemberAndTrainer(session);
        if(problem != null){
            return problem;
        }

        TrainingSession existing = found.get();
        existing.setSessionDate(session.getSessionDate());
        existing.setGoal(session.getGoal());
        existing.setDurationMinutes(session.getDurationMinutes());
        existing.setMember(memRepo.findById(session.getMember().getId()).get());
        existing.setTrainer(trainRepo.findById(session.getTrainer().getId()).get());
        sessionRepo.save(existing);
        return "Training session updated successfully";
    }

    public String deleteTrainingSession(UUID id){

        Optional<TrainingSession> found = sessionRepo.findById(id);
        if(found.isEmpty()){
            return "The training session with that id does not exist";
        }
        if(logRepo.existsByTrainingSession(found.get())){
            return "That training session has workout logs, delete them first";
        }

        sessionRepo.deleteById(id);
        return "Training session deleted successfully";
    }


    public String changeStatus(UUID id, SessionStatus newStatus){

        Optional<TrainingSession> found = sessionRepo.findById(id);
        if(found.isEmpty()){
            return "The training session with that id does not exist";
        }

        TrainingSession session = found.get();
        SessionStatus current = session.getStatus();

        boolean allowed = false;
        if(current == SessionStatus.BOOKED){
            allowed = newStatus == SessionStatus.CHECKED_IN || newStatus == SessionStatus.MISSED;
        }else if(current == SessionStatus.CHECKED_IN){
            allowed = newStatus == SessionStatus.FINISHED || newStatus == SessionStatus.MISSED;
        }

        if(!allowed){
            return "Cannot change status from " + current + " to " + newStatus;
        }

        session.setStatus(newStatus);
        sessionRepo.save(session);
        return "Training session status updated successfully";
    }

    public List<TrainingSession> getTrainingSessionsByStatus(SessionStatus status){
        return sessionRepo.findByStatusOrderBySessionDateAsc(status);
    }

    public List<TrainingSession> getTrainingSessionsBetween(LocalDate start, LocalDate end){
        return sessionRepo.findBySessionDateBetweenOrderBySessionDateAsc(start, end);
    }

    public List<Object[]> getSessionCountByStatus(){
        return sessionRepo.countSessionsByStatus();
    }

    @Transactional
    public int cancelDay(UUID trainerId, LocalDate date){
        return sessionRepo.cancelDay(trainerId, date, SessionStatus.MISSED, SessionStatus.FINISHED);
    }

    public Page<TrainingSession> getTrainingSessionsPage(Pageable pageable){
        return sessionRepo.findAll(pageable);
    }
}




