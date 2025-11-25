package com.elsashyti.gym_app.Service;

import com.elsashyti.gym_app.DTO.GymClassesDto;
import com.elsashyti.gym_app.Entity.GymClasses;
import com.elsashyti.gym_app.Mapper.MapperInterface.GymClassesMapperInterface;
import com.elsashyti.gym_app.Repository.GymClassesRepository;
import com.elsashyti.gym_app.Service.ServiceInterface.GymClassesServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GymClassesService implements GymClassesServiceInterface {

    @Autowired
    private GymClassesMapperInterface mapper;

    @Autowired
    private GymClassesRepository gymClassesRepository;

    @Override
    public GymClassesDto createGymClass(GymClassesDto gymClassesDto) {
        GymClasses gymClass = mapper.toEntity(gymClassesDto);
        return mapper.toDto(gymClassesRepository.save(gymClass));
    }

    @Override
    public List<GymClassesDto> getAllGymClasses(GymClassesDto gymClassesDto) {
        return gymClassesRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public GymClassesDto getGymClassById(Integer gymClassId) {
        return gymClassesRepository.findById(gymClassId)
                .map(mapper::toDto)
                .orElse(null);
    }

    @Override
    public GymClassesDto updateGymClass(GymClassesDto gymClassesDto) {
        return mapper.toDto(
                gymClassesRepository.save(
                        mapper.toEntity(gymClassesDto)
                )
        );
    }

    @Override
    public GymClassesDto deleteGymClass(Integer gymClassId) {
        GymClassesDto deleted = getGymClassById(gymClassId);
        gymClassesRepository.deleteById(gymClassId);
        return deleted;
    }
}
