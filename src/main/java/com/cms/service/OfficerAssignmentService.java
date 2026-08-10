package com.cms.service;
import com.cms.dto.request.OfficerAssignmentReqDto;
import com.cms.dto.request.OfficerReAssignDto;
import com.cms.dto.response.OfficerAssignmentResDto;
import com.cms.enums.AssignmentStatus;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.OfficerAssignmentMapper;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.OfficerAssignment;
import com.cms.model.StationHead;
import com.cms.repository.IncidentRepository;
import com.cms.repository.OfficerAssignmentRepository;
import com.cms.repository.OfficerRepository;
import com.cms.repository.StationHeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficerAssignmentService {

    private final OfficerAssignmentRepository officerAssignmentRepository;
    private final IncidentRepository incidentRepository;
    private final OfficerRepository officerRepository;
    private final StationHeadRepository stationHeadRepository;

    public OfficerAssignmentResDto add(OfficerAssignmentReqDto dto){

        Incident incident = incidentRepository
                .fetchById(dto.incidentId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Incident Id"));

        Officer officer = officerRepository
                .fetchById(dto.officerId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Officer Id"));

        if (officerAssignmentRepository
                .existsByIncidentId(dto.incidentId())) {

            throw new RuntimeException(
                    "Officer is already assigned to this incident"
            );

        }

        StationHead stationHead = stationHeadRepository
                .fetchById(dto.stationHeadId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Station Head Id"));

        if (incident.getStationHead().getStationHeadId()
                != dto.stationHeadId()) {

            throw new RuntimeException(
                    "This incident does not belong to this Station Head"
            );

        }

        OfficerAssignment assignment =
                OfficerAssignmentMapper.mapDtoToEntity(dto);

        assignment.setIncident(incident);
        assignment.setOfficer(officer);
        assignment.setStationHead(stationHead);
        assignment.setAssignmentStatus(
                AssignmentStatus.ASSIGNED
        );

        assignment = officerAssignmentRepository.save(assignment);

        incidentRepository.save(incident);

        return OfficerAssignmentMapper.mapEntityToDto(assignment);
    }
    public List<OfficerAssignmentResDto> getAll(int page, int size){
        Pageable pageable = PageRequest.of(page, size);

        List<OfficerAssignment> list = officerAssignmentRepository
                        .fetchAll(pageable).getContent();

        return list.stream()
                .map(OfficerAssignmentMapper::mapEntityToDto).toList();

    }
    public OfficerAssignmentResDto getById(int id){
        OfficerAssignment assignment =
                officerAssignmentRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Assignment Id"));

        return OfficerAssignmentMapper.mapEntityToDto(assignment);

    }

    public List<String> officerWorkload(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        List<Object[]> list = officerAssignmentRepository.officerWorkload(pageable).getContent();

        return list.stream().map(obj -> "Officer Id : "
                                + obj[0]
                                + " -> "
                                + obj[1]
                                + " assignments").toList();
    }


    public void reassignOfficer(OfficerReAssignDto dto){

        OfficerAssignment assignment =
                officerAssignmentRepository
                        .fetchByIncidentAndOfficer(
                                dto.incidentId(),
                                dto.oldOfficerId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Assignment Not Found"));

        Officer newOfficer =
                officerRepository.fetchById(dto.newOfficerId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "New Officer Invalid"));

        assignment.setOfficer(newOfficer);
        assignment.setRemarks(dto.remarks());

        officerAssignmentRepository.save(assignment);

    }

    public void update(int id, OfficerAssignmentReqDto dto){
        OfficerAssignment assignmentDB =
                officerAssignmentRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Assignment Id"));

        Incident incident = incidentRepository
                .fetchById(dto.incidentId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Incident Id"));

        Officer officer = officerRepository
                .fetchById(dto.officerId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Officer Id"));

        StationHead stationHead = stationHeadRepository
                .fetchById(dto.stationHeadId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Station Head Id"));

        assignmentDB.setRemarks(dto.remarks());
        assignmentDB.setIncident(incident);
        assignmentDB.setOfficer(officer);
        assignmentDB.setStationHead(stationHead);

        officerAssignmentRepository.save(assignmentDB);

    }
    public void delete(int id){
        OfficerAssignment assignment =
                officerAssignmentRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Assignment Id"));

        officerAssignmentRepository.delete(assignment);
    }

}
