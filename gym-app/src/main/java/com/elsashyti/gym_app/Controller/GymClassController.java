package com.elsashyti.gym_app.Controller;

import com.elsashyti.gym_app.DTO.GymClassesDto;
import com.elsashyti.gym_app.Service.ServiceInterface.GymClassesServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/gymapp/gymclasses")
public class GymClassController {

    @Autowired
    private GymClassesServiceInterface gymClassesServiceInterface;

    @GetMapping
    public List<GymClassesDto> getAllGymClasses(GymClassesDto gymClassesDto) {
        return gymClassesServiceInterface.getAllGymClasses(gymClassesDto);
    }

    @GetMapping("/getGymClassById/{id}")
    public GymClassesDto getGymClassById(@PathVariable("id") Integer gymClassId) {
        return gymClassesServiceInterface.getGymClassById(gymClassId);
    }

    @PostMapping("/createGymClass")
    public GymClassesDto createGymClass(@Validated @RequestBody GymClassesDto gymClassesDto) {
        return gymClassesServiceInterface.createGymClass(gymClassesDto);
    }

    @PutMapping("/updateGymClass/{id}")
    public GymClassesDto updateGymClass(@PathVariable("id") @RequestBody GymClassesDto gymClassesDto) {
        return gymClassesServiceInterface.updateGymClass(gymClassesDto);
    }

    @DeleteMapping("/deleteGymClass/{id}")
    public GymClassesDto deleteGymClass(@PathVariable("id") Integer gymClassId) {
        return gymClassesServiceInterface.deleteGymClass(gymClassId);
    }
}
