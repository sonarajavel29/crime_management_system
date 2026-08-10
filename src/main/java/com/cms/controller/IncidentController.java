package com.cms.controller;

import com.cms.dto.request.IncidentReqDto;
import com.cms.dto.request.IncidentStatusReqDto;
import com.cms.dto.response.IncidentResDto;
import com.cms.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incident")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @PostMapping("/add")
    public IncidentResDto add(
            @Valid @RequestBody IncidentReqDto incidentReqDto){

        return incidentService.add(incidentReqDto);
    }

    @GetMapping("/getall")
    public List<IncidentResDto> getAll(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam (required = false, defaultValue = "10")int size){

        return incidentService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public IncidentResDto getById(@PathVariable long id){

        return incidentService.getById(id);
    }
    @GetMapping("/getByCitizenId/{citizenId}")
    public List<IncidentResDto> getByCitizenId(
            @PathVariable long citizenId,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size){

        return incidentService
                .getByCitizenId(
                        citizenId,
                        page,
                        size);
    }

    @GetMapping("/status/{status}")
    public List<IncidentResDto> getByStatus(
            @PathVariable String status,
            @RequestParam int page,
            @RequestParam int size){

        return incidentService.getByStatus(status, page, size);
    }

    @GetMapping("/count-by-status")
    public List<String> countIncidentsByStatus(
            @RequestParam int page,
            @RequestParam int size){

        return incidentService
                .countIncidentsByStatus(page,size);
    }

    @GetMapping("/count-by-type")
    public List<String> countIncidentsByType(
            @RequestParam int page,
            @RequestParam int size){

        return incidentService
                .countIncidentsByType(page,size);
    }
    @GetMapping("/by-station-head/{stationHeadId}")
    public List<IncidentResDto> getByStationHeadId(
            @PathVariable long stationHeadId,
            @RequestParam(
                    required = false,
                    defaultValue = "0"
            ) int page,
            @RequestParam(
                    required = false,
                    defaultValue = "100"
            ) int size
    ) {

        return incidentService.getByStationHeadId(
                stationHeadId,
                page,
                size
        );

    }
    @GetMapping("/by-officer/{officerId}")
    public List<IncidentResDto>
    getIncidentsByOfficer(
            @PathVariable int officerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){

        return incidentService
                .getIncidentsByOfficer(
                        officerId,
                        page,
                        size);
    }
    @PutMapping("/update-status/{id}")
    public void updateStatus(
            @PathVariable long id,
            @RequestBody IncidentStatusReqDto request) {

        incidentService.updateStatus(id, request.status());
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id){

        incidentService.delete(id);
    }
}
