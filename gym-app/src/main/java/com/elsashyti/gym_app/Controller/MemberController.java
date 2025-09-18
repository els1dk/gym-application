package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/gymapp/members")
public class MemberController {
    @Autowired
    private MemberServiceInterface memberServiceInterface;
    @GetMapping
    public List<MemberDto> getAllMembers(MemberDto memberDto){
        return memberServiceInterface.getAllMembers(memberDto);

    }
    @GetMapping("/getMembersById/{id}")
    public MemberDto getMembersById(@PathVariable("id") Integer idMembers){
        return memberServiceInterface.getMembersById(idMembers);
    }

    @PostMapping("/createMember")
    public MemberDto createMember(@Validated @RequestBody MemberDto memberDto) {
        return memberServiceInterface.createMember(memberDto);
    }

    @PutMapping("/updateMember/{id}")
    public MemberDto updateMember(@PathVariable("id") @RequestBody MemberDto memberDto) {
        return memberServiceInterface.updateMember(memberDto);
    }

    /*@PatchMapping("/updateMember/{id}")
    public MemberDto updateMember1(@PathVariable("id") Integer idMembers, @RequestBody Map<String,Object> updates) {
        return memberServiceInterface.updateMember(idMembers,updates);
    }*/

    @DeleteMapping("/deleteMember/{id}")
    public MemberDto deleteMember(@PathVariable("id")Integer idMembers) {
        return memberServiceInterface.deleteMember(idMembers);
    }


}
