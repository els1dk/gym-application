package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MemberShipsDto;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberShipServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/gymapp/memberships")
public class MemberShipsController {
    @Autowired
    private MemberShipServiceInterface memberShipServiceInterface;
    @GetMapping
    public List<MemberShipsDto> getAllMemberShips(MemberShipsDto memberShipsDto){
        return memberShipServiceInterface.getAllMemberShips(memberShipsDto);
    }
    @GetMapping("/getMemberShipsById/{id}")
    public MemberShipsDto getMemberShipsById(@PathVariable("id")Integer idMemberShips){
        return memberShipServiceInterface.getMemberShipsById(idMemberShips);

    }
    @PostMapping("/createMemberShips")
    public MemberShipsDto createMember(@Validated @RequestBody MemberShipsDto memberShipsDto){
        return memberShipServiceInterface.createMemberShips(memberShipsDto);

    }
    @PutMapping("/updateMemberShips/{id}")
    public MemberShipsDto updateMember(@PathVariable("id")@RequestBody MemberShipsDto memberShipsDto){
        return memberShipServiceInterface.updateMemberShips(memberShipsDto);
    }
    @DeleteMapping("/deleteMember/{id}")
    public  MemberShipsDto deleteMember(@PathVariable("id")Integer idMemberShips){
        return memberShipServiceInterface.deleteMemberShips(idMemberShips);
    }
}
