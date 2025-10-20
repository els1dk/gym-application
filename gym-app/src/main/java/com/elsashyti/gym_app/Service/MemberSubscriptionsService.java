package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MemberSubscriptionsDto;
import com.elsashyti.gym_app.Entity.MemberSubscriptions;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberSubscriptionsMapperInterface;
import com.elsashyti.gym_app.Repository.MemberSubscriptionRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberSubscriptionServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MemberSubscriptionsService implements MemberSubscriptionServiceInterface {
    @Autowired
    private MemberSubscriptionsMapperInterface mapper;
    @Autowired
    private MemberSubscriptionRepository memberSubscriptionRepository;
    @Override
    public MemberSubscriptionsDto createMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto) {
        MemberSubscriptions memberSubscriptions=mapper.toEntity(memberSubscriptionsDto);
        return mapper.toDto(memberSubscriptionRepository.save(memberSubscriptions));
    }

    @Override
    public MemberSubscriptionsDto getMemberSubscriptionsById(Integer idMemberSubscriptions) {
        return memberSubscriptionRepository.findById(idMemberSubscriptions).map(mapper::toDto).orElse(null);
    }

    @Override
    public List<MemberSubscriptionsDto> getAllMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto) {
        return memberSubscriptionRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public MemberSubscriptionsDto updateMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto) {
        return mapper.toDto(memberSubscriptionRepository.save(mapper.toEntity(memberSubscriptionsDto)));
    }

    @Override
    public MemberSubscriptionsDto deleteMemberSubscriptions(Integer idMemberSubscriptions) {
        MemberSubscriptionsDto deletedObjects = getMemberSubscriptionsById(idMemberSubscriptions);
        memberSubscriptionRepository.deleteById(idMemberSubscriptions);
        return deletedObjects;
    }
}
