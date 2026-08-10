package com.cms.controller;
import com.cms.dto.request.IncidentHistoryReqDto;
import com.cms.dto.response.IncidentHistoryResDto;
import com.cms.service.IncidentHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incident-history")
@CrossOrigin(origins = "http://localhost:5173")

@RequiredArgsConstructor
public class IncidentHistoryController {

    private final IncidentHistoryService incidentHistoryService;

    @PostMapping("/add")
    public IncidentHistoryResDto add(
            @RequestBody IncidentHistoryReqDto dto){

        return incidentHistoryService.add(dto);
    }

    @GetMapping("/getAll")
    public List<IncidentHistoryResDto> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){

        return incidentHistoryService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public IncidentHistoryResDto getById(
            @PathVariable int id){

        return incidentHistoryService.getById(id);
    }

    @GetMapping("/by-incident/{incidentId}")
    public List<IncidentHistoryResDto>
    getHistoryByIncident(@PathVariable int incidentId){

        return incidentHistoryService
                .getHistoryByIncident(incidentId);
    }

    @PutMapping("/update/{id}")
    public void update(
            @PathVariable int id,
            @RequestBody IncidentHistoryReqDto dto){

        incidentHistoryService.update(id,dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(
            @PathVariable int id){

        incidentHistoryService.delete(id);
    }

}
