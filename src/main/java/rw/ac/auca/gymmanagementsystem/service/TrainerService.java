package rw.ac.auca.gymmanagementsystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rw.ac.auca.gymmanagementsystem.domain.Discipline;
import rw.ac.auca.gymmanagementsystem.domain.Trainer;
import rw.ac.auca.gymmanagementsystem.domain.TrainingZone;
import rw.ac.auca.gymmanagementsystem.repository.DisciplineRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainerRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingSessionRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingZoneRepository;


@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainRepo;

    @Autowired
    private TrainingZoneRepository zoneRepo;

    @Autowired
    private DisciplineRepository disRepo;

    @Autowired
    private TrainingSessionRepository sessionRepo;

    private String checkTrainingZone(Trainer trainer){

        if(trainer.getTrainingZone() == null){
            return null;
        }

        UUID zoneId = trainer.getTrainingZone().getId();
        if(zoneId == null || !zoneRepo.existsById(zoneId)){
            return "The training zone with that id does not exist";
        }
        return null;
    }

    private List<Discipline> resolveDisciplines(List<Discipline> disciplines){

        List<Discipline> resolved = new ArrayList<>();
        if(disciplines == null){
            return resolved;
        }

        for(Discipline discipline : disciplines){
            if(discipline.getId() == null){
                return null;
            }
            Optional<Discipline> found = disRepo.findById(discipline.getId());
            if(found.isEmpty()){
                return null;
            }
            resolved.add(found.get());
        }
        return resolved;
    }

    public String saveTrainer(Trainer trainer){

        String problem = checkTrainingZone(trainer);
        if(problem != null){
            return problem;
        }

        List<Discipline> resolved = resolveDisciplines(trainer.getDisciplines());
        if(resolved == null){
            return "That discipline does not exist";
        }

        if(trainer.getTrainingZone() != null){
            trainer.setTrainingZone(zoneRepo.findById(trainer.getTrainingZone().getId()).get());
        }
        trainer.setDisciplines(resolved);
        trainRepo.save(trainer);
        return "Trainer saved successfully";
    }

    public List<Trainer> getAllTrainers(){
        return trainRepo.findAll();
    }

    public Trainer getTrainerById(UUID id){
        return trainRepo.findById(id).orElse(null);
    }


    public String updateTrainer(UUID id, Trainer trainer){

        Optional<Trainer> found = trainRepo.findById(id);
        if(found.isEmpty()){
            return "The trainer with that id does not exist";
        }

        String problem = checkTrainingZone(trainer);
        if(problem != null){
            return problem;
        }

        Trainer existing = found.get();
        existing.setFirstName(trainer.getFirstName());
        existing.setLastName(trainer.getLastName());
        existing.setPhone(trainer.getPhone());
        if(trainer.getTrainingZone() == null){
            existing.setTrainingZone(null);
        }else{
            existing.setTrainingZone(zoneRepo.findById(trainer.getTrainingZone().getId()).get());
        }
        trainRepo.save(existing);
        return "Trainer updated successfully";
    }

    public String deleteTrainer(UUID id){

        if(!trainRepo.existsById(id)){
            return "The trainer with that id does not exist";
        }
        if(sessionRepo.existsByTrainerId(id)){
            return "The trainer cannot be deleted because it is in use";
        }

        trainRepo.deleteById(id);
        return "Trainer deleted successfully";
    }



    public List<Trainer> getTrainersByDiscipline(String name){
        return trainRepo.findTrainersByDiscipline(name);
    }

    @Transactional
    public String addDiscipline(UUID trainerId, UUID disciplineId){

        Optional<Trainer> foundTrainer = trainRepo.findById(trainerId);
        if(foundTrainer.isEmpty()){
            return "The trainer with that id does not exist";
        }
        Optional<Discipline> foundDiscipline = disRepo.findById(disciplineId);
        if(foundDiscipline.isEmpty()){
            return "That discipline does not exist";
        }

        Trainer trainer = foundTrainer.get();
        Discipline discipline = foundDiscipline.get();

        if(trainer.getDisciplines().contains(discipline)){
            return "The trainer already has that discipline";
        }

        trainer.getDisciplines().add(discipline);
        trainRepo.save(trainer);
        return "Discipline added to the trainer";
    }

    public String changeTrainingZone(UUID trainerId, int zoneNumber){

        Optional<Trainer> foundTrainer = trainRepo.findById(trainerId);
        if(foundTrainer.isEmpty()){
            return "The trainer with that id does not exist";
        }
        Optional<TrainingZone> foundZone = zoneRepo.findByZoneNumber(zoneNumber);
        if(foundZone.isEmpty()){
            return "The training zone with that zoneNumber does not exist";
        }

        if(trainRepo.existsByTrainingZoneIdAndIdNot(foundZone.get().getId(), trainerId)){
            return "That training zone is taken by another trainer";
        }

        Trainer trainer = foundTrainer.get();
        trainer.setTrainingZone(foundZone.get());
        trainRepo.save(trainer);
        return "Training zone changed successfully";
    }
}





