package com.cms.controller;
import com.cms.dto.request.OfficerAssignmentReqDto;
import com.cms.dto.request.OfficerReAssignDto;
import com.cms.dto.response.OfficerAssignmentResDto;
import com.cms.service.OfficerAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/officer-assignment")
@CrossOrigin(origins = "http://localhost:5173")

@RequiredArgsConstructor
public class OfficerAssignmentController {

    private final OfficerAssignmentService officerAssignmentService;

    @PostMapping("/add")
    public OfficerAssignmentResDto add(
            @RequestBody OfficerAssignmentReqDto dto){

        return officerAssignmentService.add(dto);
    }
    @GetMapping("/getAll")
    public List<OfficerAssignmentResDto> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return officerAssignmentService.getAll(page, size);
    }

    @GetMapping("/getById/{id}")
    public OfficerAssignmentResDto getById(
            @PathVariable int id) {

        return officerAssignmentService.getById(id);
    }
    @PutMapping("/reassign")
    public String reassignOfficer(
            @RequestBody OfficerReAssignDto dto){

        officerAssignmentService
                .reassignOfficer(dto);

        return "Officer Reassigned Successfully";
    }
    @GetMapping("/officer-workload")
    public List<String> officerWorkload(
            @RequestParam int page,
            @RequestParam int size){

        return officerAssignmentService
                .officerWorkload(page,size);
    }

    @PutMapping("/update/{id}")
    public void update(
            @PathVariable int id,
            @RequestBody OfficerAssignmentReqDto dto) {

        officerAssignmentService.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(
            @PathVariable int id) {

        officerAssignmentService.delete(id);
    }
}
