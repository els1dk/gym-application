package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MemberDto;

import java.util.List;
import java.util.Map;

public interface MemberServiceInterface {

    MemberDto createMember(MemberDto memberDto);
    MemberDto getMembersById(Integer idMembers);
    List<MemberDto> getAllMembers(MemberDto memberDto);
    MemberDto updateMember(MemberDto memberDto);
    /*MemberDto updateMember1(Integer idMembers, Map<String, Object> updates);*/
    MemberDto deleteMember(Integer idMembers);

}
