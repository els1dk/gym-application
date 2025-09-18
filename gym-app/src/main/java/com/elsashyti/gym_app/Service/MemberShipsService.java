package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.MemberShipsDto;
import com.elsashyti.gym_app.Entity.MemberShips;
import com.elsashyti.gym_app.Mapper.MapperInterface.MemberShipsMapperInterface;
import com.elsashyti.gym_app.Repository.MemberShipsRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.MemberShipServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberShipsService implements MemberShipServiceInterface {
    @Autowired
    private MemberShipsMapperInterface mapper;
    @Autowired
    private MemberShipsRepository memberShipsRepository;

    @Override
    public MemberShipsDto createMemberShips(MemberShipsDto memberShipsDto) {
        MemberShips memberShips=mapper.toEntity(memberShipsDto);
        return mapper.toDto(memberShipsRepository.save(memberShips));

    }

    @Override
    public MemberShipsDto getMemberShipsById(Integer idMemberShip) {
        return memberShipsRepository.findById(idMemberShip).map(mapper::toDto).orElse(null);

    }

    @Override
    public List<MemberShipsDto> getAllMemberShips(MemberShipsDto memberShipsDto) {
        return memberShipsRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public MemberShipsDto updateMemberShips(MemberShipsDto memberShipsDto) {
        return mapper.toDto(memberShipsRepository.save(mapper.toEntity(memberShipsDto)));
    }

    @Override
    public MemberShipsDto deleteMemberShips(Integer idMemberShips) {
        MemberShipsDto deletedObjects = getMemberShipsById(idMemberShips);
        memberShipsRepository.deleteById(idMemberShips);
        return deletedObjects;
    }
}
