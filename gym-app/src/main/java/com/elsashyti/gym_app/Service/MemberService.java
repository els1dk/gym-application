package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MemberDto;
import com.elsashyti.gym_app.Entity.Member;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberMapperInterface;
import com.elsashyti.gym_app.Repository.MemberRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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
    public List<MemberDto> getAllMembers(MemberDto memberDto) {
        return memberRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public MemberDto updateMember(MemberDto memberDto) {
        return mapper.toDto(memberRepository.save(mapper.toEntity(memberDto)));
    }

   /* @Override
    public MemberDto updateMember1(Integer idMembers, Map<String, Object> updates) {
        MemberDto memberDto= mapper.toDto(memberRepository.findById(idMembers).orElse(null));
        return mapper.toDto(memberRepository.save(mapper.toEntity(memberDto)));

    }*/

    @Override
    public MemberDto deleteMember(Integer idMembers) {
        MemberDto deletedObjects = getMembersById(idMembers);

         memberRepository.deleteById(idMembers);
         return deletedObjects;
    }

}
