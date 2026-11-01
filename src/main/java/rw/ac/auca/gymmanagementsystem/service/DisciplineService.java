package rw.ac.auca.gymmanagementsystem.service;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rw.ac.auca.gymmanagementsystem.domain.Discipline;
import rw.ac.auca.gymmanagementsystem.repository.DisciplineRepository;

@Service
public class DisciplineService {
    @Autowired
    private DisciplineRepository disRepo;

    public String saveDiscipline(Discipline discipline){
        disRepo.save(discipline);
        return "Discipline saved successfully";
    }

    public List<Discipline> getAllDisciplines(){
        return disRepo.findAll();
    }

    public Discipline getDisciplineById(UUID id){
        return disRepo.findById(id).orElse(null);
    }

    public String updateDiscipline(UUID id, Discipline discipline){

        Optional<Discipline> found = disRepo.findById(id);
        if(found.isEmpty()){
            return "The discipline with that id does not exist";
        }

        Discipline existing = found.get();
        existing.setName(discipline.getName());
        disRepo.save(existing);
        return "Discipline updated successfully";
    }

    @Transactional
    public String deleteDiscipline(UUID id){

        Optional<Discipline> found = disRepo.findById(id);
        if(found.isEmpty()){
            return "The discipline with that id does not exist";
        }
        if(!found.get().getTrainers().isEmpty()){
            return "The discipline cannot be deleted because it is in use";
        }

        disRepo.deleteById(id);
        return "Discipline deleted successfully";
    }

    public List<Discipline> getUnusedDisciplines(){
        return disRepo.findUnusedDisciplines();
    }
}
