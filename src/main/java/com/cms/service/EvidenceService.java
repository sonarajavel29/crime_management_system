package com.cms.service;
import com.cms.dto.request.EvidenceReqDto;
import com.cms.dto.request.EvidenceReviewReqDto;
import com.cms.dto.response.EvidenceResDto;
import com.cms.dto.response.UploadDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.EvidenceMapper;
import com.cms.model.Evidence;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.StationHead;
import com.cms.repository.EvidenceRepository;
import com.cms.repository.IncidentRepository;
import com.cms.repository.OfficerRepository;
import com.cms.repository.StationHeadRepository;
import com.cms.utility.UploadUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EvidenceService {

    private final EvidenceRepository evidenceRepository;
    private final IncidentRepository incidentRepository;
    private final OfficerRepository officerRepository;
    private final StationHeadRepository stationHeadRepository;
    private final UploadUtility uploadUtility;
    private static final String uploadPath = "/Users/sonali/crime-management-system/public/evidence";

    public EvidenceResDto add(EvidenceReqDto evidenceReqDto){

        Incident incident = incidentRepository.fetchById(evidenceReqDto.incidentId())
                .orElseThrow(() -> new ResourceNotFoundException("Incident Id Invalid"));

        Officer officer = officerRepository.fetchById(evidenceReqDto.officerId())
                .orElseThrow(() -> new ResourceNotFoundException("Officer Id Invalid"));

        Evidence evidence = EvidenceMapper.mapDtoToEntity(evidenceReqDto);

        evidence.setIncident(incident);
        evidence.setOfficer(officer);
        evidence.setUploadedDate(LocalDateTime.now());

        Evidence savedEvidence = evidenceRepository.save(evidence);

        return EvidenceMapper.mapEntityToDto(savedEvidence);
    }

    public List<EvidenceResDto> getAll(int page, int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Evidence> list = evidenceRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(EvidenceMapper::mapEntityToDto)
                .toList();
    }

    public EvidenceResDto getById(long id){

        Evidence evidence = evidenceRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evidence Id Invalid"));

        return EvidenceMapper.mapEntityToDto(evidence);
    }

    public List<EvidenceResDto>
    getEvidenceByIncident(int incidentId){

        return evidenceRepository
                .getEvidenceByIncident(incidentId)
                .stream()
                .map(EvidenceMapper::mapEntityToDto)
                .toList();
    }

    public List<EvidenceResDto> getEvidenceByOfficer(int officerId){

        return evidenceRepository
                .getEvidenceByOfficer(officerId)
                .stream()
                .map(EvidenceMapper::mapEntityToDto)
                .toList();
    }
    public EvidenceResDto reviewEvidence(
            long evidenceId,
            EvidenceReviewReqDto dto
    ) {

        Evidence evidence = evidenceRepository
                .fetchById(evidenceId)
                .orElseThrow(() ->
                        new RuntimeException("Invalid Evidence ID")
                );

        StationHead stationHead = stationHeadRepository
                .fetchById(dto.stationHeadId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Station Head ID")
                );

        if (
                evidence.getIncident()
                        .getStationHead()
                        .getStationHeadId()
                        != stationHead.getStationHeadId()
        ) {

            throw new RuntimeException(
                    "This evidence does not belong to this Station Head"
            );

        }

        if (
                !dto.approvalStatus().equals("APPROVED") &&
                        !dto.approvalStatus().equals("REJECTED")
        ) {

            throw new RuntimeException("Invalid approval status");

        }

        evidence.setApprovalStatus(dto.approvalStatus());

        evidence.setReviewRemarks(dto.reviewRemarks());

        evidence = evidenceRepository.save(evidence);

        return EvidenceMapper.mapEntityToDto(evidence);

    }

    public List<EvidenceResDto> getByStationHeadId(
            long stationHeadId,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        return evidenceRepository
                .getByStationHeadId(
                        stationHeadId,
                        pageable
                )
                .getContent()
                .stream()
                .map(EvidenceMapper::mapEntityToDto)
                .toList();

    }


    public void update(long id, EvidenceReqDto evidenceReqDto){

        Evidence evidenceDB = evidenceRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evidence Id Invalid"));

        evidenceDB.setFileName(evidenceReqDto.fileName());
        evidenceDB.setFileType(evidenceReqDto.fileType());

        evidenceRepository.save(evidenceDB);
    }

    public void delete(long id){

        Evidence evidence = evidenceRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evidence Id Invalid"));

        evidence.setActive(false);

        evidenceRepository.save(evidence);
    }
    public UploadDto uploadFile(long evidenceId, MultipartFile file) throws IOException {

        Evidence evidence = evidenceRepository.fetchById(evidenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Evidence not found"));

        uploadUtility.validateEvidenceFile(file);

        Path uPathDir = Paths.get(uploadPath);

        if (!Files.exists(uPathDir)) {
            Files.createDirectories(uPathDir);
        }

        Path filePath = uPathDir.resolve(
                Objects.requireNonNull(file.getOriginalFilename())
        );

        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING
        );

        evidence.setFileName(file.getOriginalFilename());
        evidence.setFileType(file.getContentType());
        evidence.setUploadedDate(LocalDateTime.now());

        // Store only the filename in DB
        evidence.setFilePath(file.getOriginalFilename());

        evidence = evidenceRepository.save(evidence);

        return new UploadDto(
                evidence.getEvidenceId(),
                evidence.getFilePath(),
                file.getOriginalFilename(),
                "File upload success"
        );
    }

}
