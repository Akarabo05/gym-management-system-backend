package rw.ac.auca.gymmanagementsystem.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rw.ac.auca.gymmanagementsystem.domain.TrainingZone;
import rw.ac.auca.gymmanagementsystem.service.TrainingZoneService;

@RestController
@RequestMapping (value="/api/training-zones")
public class TrainingZoneController {

    @Autowired
    private TrainingZoneService zoneServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveTrainingZone(@RequestBody TrainingZone zone){

        String returnedMessage = zoneServe.saveTrainingZone(zone);

        if(returnedMessage.equals("Training zone saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllTrainingZones(){
        return new ResponseEntity<>(zoneServe.getAllTrainingZones(), HttpStatus.OK);
    }

    @GetMapping(value = "/free")
    public ResponseEntity<?> getFreeTrainingZones(){
        return new ResponseEntity<>(zoneServe.getFreeTrainingZones(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTrainingZoneById(@PathVariable UUID id){

        TrainingZone zone = zoneServe.getTrainingZoneById(id);

        if(zone == null){
            return new ResponseEntity<>("The training zone with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(zone, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateTrainingZone(@PathVariable UUID id, @RequestBody TrainingZone zone){

        String returnedMessage = zoneServe.updateTrainingZone(id, zone);

        if(returnedMessage.equals("Training zone updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The training zone with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteTrainingZone(@PathVariable UUID id){

        String returnedMessage = zoneServe.deleteTrainingZone(id);

        if(returnedMessage.equals("Training zone deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The training zone with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }
        }
