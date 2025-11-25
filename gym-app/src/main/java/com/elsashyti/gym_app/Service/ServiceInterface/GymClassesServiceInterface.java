package com.elsashyti.gym_app.Service.ServiceInterface;

import com.elsashyti.gym_app.DTO.GymClassesDto;

import java.util.List;

public interface GymClassesServiceInterface {

    GymClassesDto createGymClass(GymClassesDto gymClassesDto);

    List<GymClassesDto> getAllGymClasses(GymClassesDto gymClassesDto);

    GymClassesDto getGymClassById(Integer gymClassId);

    GymClassesDto updateGymClass(GymClassesDto gymClassesDto);

    GymClassesDto deleteGymClass(Integer gymClassId);
}
