package rw.ac.auca.gymmanagementsystem.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.ac.auca.gymmanagementsystem.domain.Trainer;
import rw.ac.auca.gymmanagementsystem.service.TrainerService;

@RestController
@RequestMapping (value="/api/trainers")
public class TrainerController {

    @Autowired
    private TrainerService trainServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveTrainer(@RequestBody Trainer trainer){

        String returnedMessage = trainServe.saveTrainer(trainer);

        if(returnedMessage.equals("Trainer saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllTrainers(){
        return new ResponseEntity<>(trainServe.getAllTrainers(), HttpStatus.OK);
    }


    @GetMapping(value = "/by-discipline")
    public ResponseEntity<?> getTrainersByDiscipline(@RequestParam String name){
        return new ResponseEntity<>(trainServe.getTrainersByDiscipline(name), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTrainerById(@PathVariable UUID id){

        Trainer trainer = trainServe.getTrainerById(id);

        if(trainer == null){
            return new ResponseEntity<>("The trainer with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(trainer, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateTrainer(@PathVariable UUID id, @RequestBody Trainer trainer){

        String returnedMessage = trainServe.updateTrainer(id, trainer);

        if(returnedMessage.equals("Trainer updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteTrainer(@PathVariable UUID id){

        String returnedMessage = trainServe.deleteTrainer(id);

        if(returnedMessage.equals("Trainer deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The trainer with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @PutMapping(value = "/{trainerId}/disciplines/{disciplineId}")
    public ResponseEntity<?> addDiscipline(@PathVariable UUID trainerId, @PathVariable UUID disciplineId){

        String returnedMessage = trainServe.addDiscipline(trainerId, disciplineId);

        if(returnedMessage.equals("Discipline added to the trainer")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The trainer with that id does not exist") || returnedMessage.equals("That discipline does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @PatchMapping(value = "/{trainerId}/training-zone")
    public ResponseEntity<?> changeTrainingZone(@PathVariable UUID trainerId, @RequestParam int zoneNumber){

        String returnedMessage = trainServe.changeTrainingZone(trainerId, zoneNumber);

        if(returnedMessage.equals("Training zone changed successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The trainer with that id does not exist") || returnedMessage.equals("The training zone with that zoneNumber does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }
}

