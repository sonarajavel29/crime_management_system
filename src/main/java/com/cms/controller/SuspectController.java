package com.cms.controller;

import com.cms.dto.request.SuspectReqDto;
import com.cms.dto.response.SuspectResDto;
import com.cms.service.SuspectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suspect")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class SuspectController {

    private final SuspectService suspectService;

    @PostMapping("/add")
    public ResponseEntity<SuspectResDto> addSuspect(@RequestBody SuspectReqDto reqDto) {
        return ResponseEntity.ok(suspectService.add(reqDto));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<SuspectResDto>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(suspectService.getAll(page, size));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<SuspectResDto> getById(@PathVariable long id) {
        return ResponseEntity.ok(suspectService.getById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SuspectResDto>> searchSuspects(
            @RequestParam(required = false, defaultValue = "") String query,
            @RequestParam(required = false, defaultValue = "NAME") String type
    ) {
        return ResponseEntity.ok(suspectService.searchSuspects(query, type));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateSuspect(@PathVariable long id, @RequestBody SuspectReqDto reqDto) {
        suspectService.update(id, reqDto);
        return ResponseEntity.ok("Suspect updated successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSuspect(@PathVariable long id) {
        suspectService.delete(id);
        return ResponseEntity.ok("Suspect deleted successfully");
    }
}