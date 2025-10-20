package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.MemberSubscriptionsDto;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberSubscriptionServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/gymapp/membersubscriptions")
public class MemberSubscriptionsController {
    @Autowired
    private MemberSubscriptionServiceInterface memberSubscriptionServiceInterface;
    @GetMapping
    public List<MemberSubscriptionsDto> getAllMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto){
        return memberSubscriptionServiceInterface.getAllMemberSubscriptions(memberSubscriptionsDto);
    }
    @GetMapping("/getMemberSubscriptionsById/{id}")
    public MemberSubscriptionsDto getMemberSubscriptionsById(@PathVariable("id")Integer idMemberSubscriptions){
        return memberSubscriptionServiceInterface.getMemberSubscriptionsById(idMemberSubscriptions);
    }
    @PostMapping("/createMemberSubscriptions")
    public MemberSubscriptionsDto createMemberSubscriptions(@Validated @RequestBody MemberSubscriptionsDto  memberSubscriptionsDto){
        return memberSubscriptionServiceInterface.createMemberSubscriptions(memberSubscriptionsDto);
    }
    @PatchMapping("/updateMember/{id}")
    public MemberSubscriptionsDto updateMemberSubscriptions(@PathVariable("id")@RequestBody MemberSubscriptionsDto memberSubscriptionsDto){
        return memberSubscriptionServiceInterface.updateMemberSubscriptions(memberSubscriptionsDto);
    }
    @DeleteMapping("/deleteMemberSubscriptions/{id}")
    public MemberSubscriptionsDto deleteMemberSubscriptions(@PathVariable("id")Integer idMemberSubscriptions){
        return memberSubscriptionServiceInterface.deleteMemberSubscriptions(idMemberSubscriptions);
    }
}
