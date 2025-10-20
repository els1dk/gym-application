package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MemberSubscriptionsDto;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface MemberSubscriptionServiceInterface {
    MemberSubscriptionsDto createMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto);
    MemberSubscriptionsDto getMemberSubscriptionsById(Integer idMemberSubscriptions);
    List<MemberSubscriptionsDto> getAllMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto);
    MemberSubscriptionsDto updateMemberSubscriptions(MemberSubscriptionsDto memberSubscriptionsDto);
    MemberSubscriptionsDto deleteMemberSubscriptions(Integer idMemberSubscriptions);
}
