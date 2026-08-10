package com.cms.controller;
import com.cms.dto.request.StationHeadReqDto;
import com.cms.dto.response.StationHeadResDto;

import com.cms.service.StationHeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/stationhead")
@CrossOrigin(origins = "http://localhost:5173")

@RequiredArgsConstructor
public class StationHeadController {

    private final StationHeadService stationHeadService;

    @PostMapping("/add")
    public StationHeadResDto add(
            @Valid @RequestBody StationHeadReqDto stationHeadReqDto) {

        return stationHeadService.add(stationHeadReqDto);
    }

    @GetMapping("/getall")
    public List<StationHeadResDto> getAll(
            @RequestParam int page,
            @RequestParam int size) {

        return stationHeadService.getAll(page, size);
    }

    @GetMapping("/getById/{id}")
    public StationHeadResDto getById(@PathVariable long id) {

        return stationHeadService.getById(id);
    }

    @GetMapping("/me")
    public StationHeadResDto getMyProfile(
            Principal principal
    ) {
        return stationHeadService.getByUsername(
                principal.getName()
        );
    }

    @PutMapping("/update/{id}")
    public void update(
            @PathVariable long id,
            @Valid @RequestBody StationHeadReqDto stationHeadReqDto) {

        stationHeadService.update(id, stationHeadReqDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {

        stationHeadService.delete(id);
    }
}
