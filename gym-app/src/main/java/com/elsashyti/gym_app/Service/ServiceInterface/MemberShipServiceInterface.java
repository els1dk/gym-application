package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.MemberShipsDto;

import java.util.List;

public interface MemberShipServiceInterface {
    MemberShipsDto createMemberShips(MemberShipsDto memberShipsDto);
    MemberShipsDto getMemberShipsById(Integer idMemberShip);
    List<MemberShipsDto> getAllMemberShips(MemberShipsDto memberShipsDto);
    MemberShipsDto updateMemberShips(MemberShipsDto memberShipsDto);
    MemberShipsDto deleteMemberShips(Integer idMemberShips);



}
