package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MemberDto;

public interface MemberServiceInterface {

    MemberDto createMember(MemberDto memberDto);
    MemberDto getMembersById(Integer idMembers);
    MemberDto updateMember(MemberDto memberDto);
    MemberDto deleteMember(Integer idMembers);

}
