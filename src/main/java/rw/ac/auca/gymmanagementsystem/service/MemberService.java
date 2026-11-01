package rw.ac.auca.gymmanagementsystem.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.ac.auca.gymmanagementsystem.domain.Member;
import rw.ac.auca.gymmanagementsystem.repository.MemberRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainerRepository;
import rw.ac.auca.gymmanagementsystem.repository.TrainingSessionRepository;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memRepo;

    @Autowired
    private TrainerRepository trainRepo;

    @Autowired
    private TrainingSessionRepository sessionRepo;

    public String saveMember(Member member){

        if(memRepo.existsByMembershipNumber(member.getMembershipNumber())){
            return "A member with that membership number already exists";
        }

        memRepo.save(member);
        return "Member saved successfully";
    }

    public List<Member> getAllMembers(){
        return memRepo.findAll();
    }

    public Member getMemberById(UUID id){
        return memRepo.findById(id).orElse(null);
    }

    public String updateMember(UUID id, Member member){

        Optional<Member> found = memRepo.findById(id);
        if(found.isEmpty()){
            return "The member with that id does not exist";
        }

        if(memRepo.existsByMembershipNumberAndIdNot(member.getMembershipNumber(), id)){
            return "A member with that membership number already exists";
        }

        Member existing = found.get();
        existing.setFirstName(member.getFirstName());
        existing.setLastName(member.getLastName());
        existing.setMembershipNumber(member.getMembershipNumber());
        existing.setPhone(member.getPhone());
        memRepo.save(existing);
        return "Member updated successfully";
    }

    public String deleteMember(UUID id){

        if(!memRepo.existsById(id)){
            return "The member with that id does not exist";
        }
        if(sessionRepo.existsByMemberId(id)){
            return "The member cannot be deleted because it is in use";
        }

        memRepo.deleteById(id);
        return "Member deleted successfully";
    }

    public List<Member> getMembersByLastName(String lastName){
        return memRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    public List<Member> getMembersOfTrainer(UUID trainerId){

        if(!trainRepo.existsById(trainerId)){
            return null;
        }
        return memRepo.findMembersOfTrainer(trainerId);
    }
}