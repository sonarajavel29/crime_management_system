package com.cms.controller;
import com.cms.dto.request.EvidenceReqDto;
import com.cms.dto.request.EvidenceReviewReqDto;
import com.cms.dto.response.EvidenceResDto;
import com.cms.service.EvidenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.cms.dto.response.UploadDto;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

import java.util.List;

@RestController
@RequestMapping("/api/evidence")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class EvidenceController {

    private final EvidenceService evidenceService;

    @PostMapping("/add")
    public EvidenceResDto add(
            @Valid @RequestBody EvidenceReqDto evidenceReqDto){

        return evidenceService.add(evidenceReqDto);
    }

    @GetMapping("/getall")
    public List<EvidenceResDto> getAll(
            @RequestParam int page,
            @RequestParam int size){

        return evidenceService.getAll(page,size);
    }

    @GetMapping("/getById/{id}")
    public EvidenceResDto getById(@PathVariable long id){

        return evidenceService.getById(id);
    }


    @GetMapping("/by-incident/{incidentId}")
    public List<EvidenceResDto>
    getEvidenceByIncident(@PathVariable int incidentId){

        return evidenceService
                .getEvidenceByIncident(incidentId);
    }

    @GetMapping("/by-officer/{officerId}")
    public List<EvidenceResDto>
    getEvidenceByOfficer(@PathVariable int officerId){

        return evidenceService.getEvidenceByOfficer(officerId);
    }
    @GetMapping("/by-station-head/{stationHeadId}")
    public List<EvidenceResDto> getByStationHeadId(
            @PathVariable long stationHeadId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size
    ) {

        return evidenceService.getByStationHeadId(
                stationHeadId,
                page,
                size
        );

    }

    @PutMapping("/review/{evidenceId}")
    public EvidenceResDto reviewEvidence(
            @PathVariable long evidenceId,
            @RequestBody EvidenceReviewReqDto dto
    ) {

        return evidenceService.reviewEvidence(
                evidenceId,
                dto
        );

    }

    @PutMapping("/update/{id}")
    public void update(
            @PathVariable long id,
            @Valid @RequestBody EvidenceReqDto evidenceReqDto){

        evidenceService.update(id, evidenceReqDto);
    }

    @PutMapping("/delete/{id}")
    public void delete(@PathVariable long id){

        evidenceService.delete(id);
    }

    @PostMapping("/file/upload/{evidenceId}")
    public UploadDto uploadEvidenceFile(
            @PathVariable long evidenceId,
            @RequestParam("eFile") MultipartFile file) throws IOException, InterruptedException {

        return evidenceService.uploadFile(evidenceId, file);
    }
}
