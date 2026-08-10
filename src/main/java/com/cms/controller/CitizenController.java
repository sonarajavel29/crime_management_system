package com.cms.controller;

import com.cms.dto.request.CitizenReqDto;
import com.cms.dto.response.CitizenResDto;
import com.cms.service.CitizenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citizen")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CitizenController {

    private final CitizenService citizenService;

    @PostMapping("/add")
    public CitizenResDto add(
            @Valid @RequestBody CitizenReqDto citizenReqDto){

        return citizenService.add(citizenReqDto);
    }

    @GetMapping("/getall")
    public List<CitizenResDto> getAll(
            @RequestParam (required = false, defaultValue = "0")int page,
            @RequestParam(required = false, defaultValue = "10") int size){

        return citizenService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public CitizenResDto getById(@PathVariable long id){

        return citizenService.getById(id);
    }
    @GetMapping("/getByUsername/{username}")
    public CitizenResDto getByUsername(
            @PathVariable String username
    ) {
        return citizenService.getByUsername(username);
    }

    @PutMapping("/update/{id}")
    public void update(
            @PathVariable long id,
            @Valid @RequestBody CitizenReqDto citizenReqDto){

        citizenService.update(id,citizenReqDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id){

        citizenService.delete(id);
    }


}
