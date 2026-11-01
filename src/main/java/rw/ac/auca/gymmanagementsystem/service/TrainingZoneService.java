package rw.ac.auca.gymmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.ac.auca.gymmanagementsystem.domain.TrainingZone;
import rw.ac.auca.gymmanagementsystem.repository.TrainerRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingZoneRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TrainingZoneService {

    @Autowired
    private TrainingZoneRepository zoneRepo;

    @Autowired
    private TrainerRepository trainRepo;

    public String saveTrainingZone(TrainingZone zone){

        if(zoneRepo.findByZoneNumber(zone.getZoneNumber()).isPresent()){
            return "A training zone with that zone number already exists";
        }

        zoneRepo.save(zone);
        return "Training zone saved successfully";
    }

    public List<TrainingZone> getAllTrainingZones(){
        return zoneRepo.findAll();
    }

    public TrainingZone getTrainingZoneById(UUID id){
        return zoneRepo.findById(id).orElse(null);
    }

    public String updateTrainingZone(UUID id, TrainingZone zone){

        Optional<TrainingZone> found = zoneRepo.findById(id);
        if(found.isEmpty()){
            return "The training zone with that id does not exist";
        }

        Optional<TrainingZone> sameNumber = zoneRepo.findByZoneNumber(zone.getZoneNumber());
        if(sameNumber.isPresent() && !sameNumber.get().getId().equals(id)){
            return "A training zone with that zone number already exists";
        }

        TrainingZone existing = found.get();
        existing.setZoneNumber(zone.getZoneNumber());
        existing.setName(zone.getName());
        zoneRepo.save(existing);
        return "Training zone updated successfully";
    }

    public String deleteTrainingZone(UUID id){

        if(!zoneRepo.existsById(id)){
            return "The training zone with that id does not exist";
        }
        if(trainRepo.existsByTrainingZoneId(id)){
            return "The training zone cannot be deleted because it is in use";
        }

        zoneRepo.deleteById(id);
        return "Training zone deleted successfully";
    }

    public List<TrainingZone> getFreeTrainingZones(){
        return zoneRepo.findFreeTrainingZones();
    }
}



