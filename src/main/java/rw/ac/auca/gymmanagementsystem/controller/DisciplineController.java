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

import rw.ac.auca.gymmanagementsystem.domain.Discipline;
import rw.ac.auca.gymmanagementsystem.service.DisciplineService;

@RestController
@RequestMapping (value="/api/disciplines")
public class DisciplineController {

    @Autowired
    private DisciplineService disServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveDiscipline(@RequestBody Discipline discipline){
        String returnedMessage = disServe.saveDiscipline(discipline);
        return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllDisciplines(){
        return new ResponseEntity<>(disServe.getAllDisciplines(), HttpStatus.OK);
    }

    @GetMapping(value = "/unused")
    public ResponseEntity<?> getUnusedDisciplines(){
        return new ResponseEntity<>(disServe.getUnusedDisciplines(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getDisciplineById(@PathVariable UUID id){

        Discipline discipline = disServe.getDisciplineById(id);

        if(discipline == null){
            return new ResponseEntity<>("The discipline with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(discipline, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateDiscipline(@PathVariable UUID id, @RequestBody Discipline discipline){

        String returnedMessage = disServe.updateDiscipline(id, discipline);

        if(returnedMessage.equals("Discipline updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteDiscipline(@PathVariable UUID id){

        String returnedMessage = disServe.deleteDiscipline(id);

        if(returnedMessage.equals("Discipline deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The discipline with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }
}




