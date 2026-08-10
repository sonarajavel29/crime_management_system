package com.cms.controller;
import com.cms.dto.request.OfficerReqDto;
import com.cms.dto.response.OfficerResDto;
import com.cms.model.Officer;
import com.cms.service.OfficerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/officer")
@CrossOrigin(origins = "http://localhost:5173")

@RequiredArgsConstructor
public class OfficerController {
    private final OfficerService officerService;

    @PostMapping("/add")
    public OfficerResDto add(@Valid @RequestBody OfficerReqDto dto){

        return officerService.add(dto);
    }

    @GetMapping("/getall")
    public List<OfficerResDto> getAll(
            @RequestParam int page,
            @RequestParam int size){

        return officerService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public OfficerResDto getById(@PathVariable long id){

        return officerService.getById(id);
    }

    @GetMapping("/by-station-head/{stationHeadId}")
    public List<OfficerResDto>
    getOfficersByStationHead(@PathVariable int stationHeadId){

        return officerService.getOfficersByStationHead(stationHeadId);
    }
    @GetMapping("/me")
    public OfficerResDto getMyProfile(
            Principal principal
    ) {
        return officerService.getByUsername(
                principal.getName()
        );
    }
    @PutMapping("/update/{id}")
    public void update(@PathVariable long id,
                       @Valid @RequestBody OfficerReqDto dto){

        officerService.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id){

        officerService.delete(id);
    }
}
