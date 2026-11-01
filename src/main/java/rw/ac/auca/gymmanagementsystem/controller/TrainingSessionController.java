package rw.ac.auca.gymmanagementsystem.controller;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

import rw.ac.auca.gymmanagementsystem.domain.SessionStatus;
import rw.ac.auca.gymmanagementsystem.domain.TrainingSession;
import rw.ac.auca.gymmanagementsystem.service.TrainingSessionService;

@RestController
@RequestMapping (value="/api/training-sessions")
public class TrainingSessionController {

    @Autowired
    private TrainingSessionService sessionServe;


    @PostMapping(value = "/save")
    public ResponseEntity<?> saveTrainingSession(@RequestBody TrainingSession session){

        String returnedMessage = sessionServe.saveTrainingSession(session);

        if(returnedMessage.equals("Training session saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else if(returnedMessage.equals("The member with that id does not exist") || returnedMessage.equals("The trainer with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else if(returnedMessage.equals("Trainer already has a session on that date")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllTrainingSessions(){
        return new ResponseEntity<>(sessionServe.getAllTrainingSessions(), HttpStatus.OK);
    }

    @GetMapping(value = "/by-status")
    public ResponseEntity<?> getTrainingSessionsByStatus(@RequestParam SessionStatus status){
        return new ResponseEntity<>(sessionServe.getTrainingSessionsByStatus(status), HttpStatus.OK);
    }

    @GetMapping(value = "/between")
    public ResponseEntity<?> getTrainingSessionsBetween(@RequestParam String start, @RequestParam String end){

        if(!isValidDate(start) || !isValidDate(end)){
            return new ResponseEntity<>("Dates must be valid and in yyyy-MM-dd format", HttpStatus.BAD_REQUEST);
        }

        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);

        if(startDate.isAfter(endDate)){
            return new ResponseEntity<>("Start date must not be after end date", HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(sessionServe.getTrainingSessionsBetween(startDate, endDate), HttpStatus.OK);
    }

    @GetMapping(value = "/stats/by-status")
    public ResponseEntity<?> getSessionCountByStatus(){
        return new ResponseEntity<>(sessionServe.getSessionCountByStatus(), HttpStatus.OK);
    }

    @PatchMapping(value = "/cancel-day")
    public ResponseEntity<?> cancelDay(@RequestParam UUID trainerId, @RequestParam String date){

        if(!isValidDate(date)){
            return new ResponseEntity<>("Date must be valid and in yyyy-MM-dd format", HttpStatus.BAD_REQUEST);
        }

        int cancelled = sessionServe.cancelDay(trainerId, LocalDate.parse(date));

        return new ResponseEntity<>(cancelled + " training sessions cancelled", HttpStatus.OK);
    }

    @GetMapping(value = "/page")
    public ResponseEntity<?> getTrainingSessionsPage(@RequestParam int page,
                                                     @RequestParam int size,
                                                     @RequestParam String sort){

        if(page < 0 || size < 1){
            return new ResponseEntity<>("Page must be 0 or more and size must be at least 1", HttpStatus.BAD_REQUEST);
        }

        String[] sortParts = sort.split(",", 2);
        String field = sortParts[0];
        String direction = sortParts.length > 1 ? sortParts[1] : "asc";

        if(!field.equals("sessionDate") && !field.equals("goal") && !field.equals("status") && !field.equals("durationMinutes")){
            return new ResponseEntity<>("Sort field must be sessionDate, goal, status or durationMinutes", HttpStatus.BAD_REQUEST);
        }

        if(!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")){
            return new ResponseEntity<>("Sort direction must be asc or desc", HttpStatus.BAD_REQUEST);
        }

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, field));

        return new ResponseEntity<>(sessionServe.getTrainingSessionsPage(pageable), HttpStatus.OK);
    }

    @PatchMapping(value = "/{id}/status")
    public ResponseEntity<?> changeStatus(@PathVariable UUID id, @RequestParam SessionStatus status){

        String returnedMessage = sessionServe.changeStatus(id, status);

        if(returnedMessage.equals("Training session status updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The training session with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTrainingSessionById(@PathVariable UUID id){

        TrainingSession session = sessionServe.getTrainingSessionById(id);

        if(session == null){
            return new ResponseEntity<>("The training session with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(session, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateTrainingSession(@PathVariable UUID id, @RequestBody TrainingSession session){

        String returnedMessage = sessionServe.updateTrainingSession(id, session);

        if(returnedMessage.equals("Training session updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The training session with that id does not exist")
                || returnedMessage.equals("The member with that id does not exist")
                || returnedMessage.equals("The trainer with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteTrainingSession(@PathVariable UUID id){

        String returnedMessage = sessionServe.deleteTrainingSession(id);

        if(returnedMessage.equals("Training session deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The training session with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    private boolean isValidDate(String date) {

        if(date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")){
            return false;
        }

        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        if(month < 1 || month > 12){
            return false;
        }

        return day >= 1 && day <= YearMonth.of(year, month).lengthOfMonth();
    }
}



