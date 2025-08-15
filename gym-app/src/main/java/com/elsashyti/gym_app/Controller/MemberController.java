package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/gymapp")
public class MemberController {
    @Autowired
    private MemberServiceInterface memberServiceInterface;
    @GetMapping("/getMembersById")
    public MemberDto getMembersById(@Validated @RequestParam(name = "id")Integer idMembers){
        return memberServiceInterface.getMembersById(idMembers);
    }

    @PostMapping("/createMember")
    public MemberDto createMember(@Validated @RequestBody MemberDto memberDto) {
        return memberServiceInterface.createMember(memberDto);
    }

    @PutMapping("/updateMember")
    public MemberDto updateMember(@Validated @RequestBody MemberDto memberDto) {
        return memberServiceInterface.updateMember(memberDto);
    }

    @DeleteMapping("/deleteMember")
    public MemberDto deleteMember(@Validated @RequestParam(name = "id") Integer idMembers) {
        return memberServiceInterface.deleteMember(idMembers);
    }


}
