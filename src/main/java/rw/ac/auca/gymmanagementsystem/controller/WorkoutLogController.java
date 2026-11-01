package rw.ac.auca.gymmanagementsystem.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.ac.auca.gymmanagementsystem.domain.WorkoutLog;
import rw.ac.auca.gymmanagementsystem.service.WorkoutLogService;

@RestController
@RequestMapping (value="/api/workout-logs")
public class WorkoutLogController {

    @Autowired
    private WorkoutLogService logServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveWorkoutLog(@RequestParam UUID trainingSessionId, @RequestBody WorkoutLog workoutLog){

        String returnedMessage = logServe.saveWorkoutLog(trainingSessionId, workoutLog);

        if(returnedMessage.equals("Workout log saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else if(returnedMessage.equals("The training session with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllWorkoutLogs(){
        return new ResponseEntity<>(logServe.getAllWorkoutLogs(), HttpStatus.OK);
    }

    @GetMapping(value = "/member/{membershipNumber}")
    public ResponseEntity<?> getWorkoutLogsOfMember(@PathVariable String membershipNumber){
        return new ResponseEntity<>(logServe.getWorkoutLogsOfMember(membershipNumber), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteWorkoutLog(@PathVariable UUID id){

        String returnedMessage = logServe.deleteWorkoutLog(id);

        if(returnedMessage.equals("Workout log deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }
}

