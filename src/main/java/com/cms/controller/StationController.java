package com.cms.controller;

import com.cms.dto.request.StationReqDto;
import com.cms.dto.response.StationResDto;
import com.cms.model.Station;
import com.cms.service.StationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/station")
@CrossOrigin(origins = "http://localhost:5173")

@RequiredArgsConstructor
public class StationController {

    private final StationService stationService;

    @PostMapping("/add")
    public Station add(@RequestBody StationReqDto stationReqDto) {

        return stationService.add(stationReqDto);
    }

    @GetMapping("/getall")
    public List<StationResDto> getAll(@RequestParam Integer page,
                                      @RequestParam Integer size) {
        return stationService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public StationResDto getById(@PathVariable int id) {

        return stationService.getById(id);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id,
                       @Valid @RequestBody StationReqDto stationReqDto) {

        stationService.update(id, stationReqDto);

    }
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {

        stationService.delete(id);
    }

}