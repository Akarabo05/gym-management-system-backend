package rw.ac.auca.gymmanagementsystem.controller;

import java.util.List;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.ac.auca.gymmanagementsystem.domain.Member;
import rw.ac.auca.gymmanagementsystem.service.MemberService;

@RestController
@RequestMapping (value="/api/members")
public class MemberController {

    @Autowired
    private MemberService memServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveMember(@RequestBody Member member){

        String returnedMessage = memServe.saveMember(member);

        if(returnedMessage.equals("Member saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllMembers(){
        return new ResponseEntity<>(memServe.getAllMembers(), HttpStatus.OK);
    }

    @GetMapping(value = "/by-last-name")
    public ResponseEntity<?> getMembersByLastName(@RequestParam String lastName){
        return new ResponseEntity<>(memServe.getMembersByLastName(lastName), HttpStatus.OK);
    }

    @GetMapping(value = "/of-trainer/{trainerId}")
    public ResponseEntity<?> getMembersOfTrainer(@PathVariable UUID trainerId){

        List<Member> members = memServe.getMembersOfTrainer(trainerId);

        if(members == null){
            return new ResponseEntity<>("The trainer with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(members, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getMemberById(@PathVariable UUID id){

        Member member = memServe.getMemberById(id);

        if(member == null){
            return new ResponseEntity<>("The member with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(member, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateMember(@PathVariable UUID id, @RequestBody Member member){

        String returnedMessage = memServe.updateMember(id, member);

        if(returnedMessage.equals("Member updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The member with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteMember(@PathVariable UUID id){

        String returnedMessage = memServe.deleteMember(id);

        if(returnedMessage.equals("Member deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The member with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }
}




