package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Entity.Member;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberMapperInterface;
import com.elsashyti.gym_app.Repository.MemberRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberService implements MemberServiceInterface {
    @Autowired
    private MemberMapperInterface mapper;
    @Autowired
    private MemberRepository memberRepository;


    @Override
    public MemberDto createMember(MemberDto memberDto) {
        Member member = mapper.toEntity(memberDto);
        return mapper.toDto(memberRepository.save(member));
    }

    @Override
    public MemberDto getMembersById(Integer idMembers) {
        return memberRepository.findById(idMembers).map(mapper::toDto).orElse(null);
    }

    @Override
    public MemberDto updateMember(MemberDto memberDto) {
        Member member = memberRepository.findById(memberDto.getMember_id()).orElseThrow(()->new RuntimeException("member not founf"));

        member.setFirst_name(memberDto.getFirst_name());
        member.setLast_Name(memberDto.getLast_name());
        member.setJoin_date(memberDto.getJoin_date());
        member.setEmail(memberDto.getEmail());
        member.setGender(memberDto.getGender());
        member.setCreatedAt(memberDto.getCreated_at());
        member.setDate_of_birth(memberDto.getDate_of_birth());
        member.setPhone(memberDto.getPhone());
        member.setMembership_status(memberDto.getMembership_status());
        return mapper.toDto(memberRepository.save(member));
    }

    @Override
    public MemberDto deleteMember(Integer idMembers) {
        MemberDto deletedObjects = getMembersById(idMembers);

         memberRepository.deleteById(idMembers);
         return deletedObjects;
    }

}
