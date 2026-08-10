package com.cms.service;

import com.cms.dto.request.IncidentReqDto;
import com.cms.dto.response.IncidentResDto;
import com.cms.enums.AssignmentStatus;
import com.cms.enums.IncidentStatus;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentMapper;
import com.cms.model.Citizen;
import com.cms.model.Incident;
import com.cms.model.StationHead;
import com.cms.model.Station;
import com.cms.repository.StationRepository;
import com.cms.repository.CitizenRepository;
import com.cms.repository.IncidentRepository;
import com.cms.repository.StationHeadRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final CitizenRepository citizenRepository;
    private final StationHeadRepository stationHeadRepository;
    private final StationRepository stationRepository;

    public IncidentResDto add(IncidentReqDto incidentReqDto){

        Citizen citizen = citizenRepository
                .fetchById(incidentReqDto.citizenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Citizen Id Invalid"));

        Station station = stationRepository
                .fetchById(incidentReqDto.stationId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Station Id Invalid"));

        StationHead stationHead = stationHeadRepository
                .findActiveByStationId(station.getStationId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No active Station Head found for this station"
                        ));

        Incident incident = IncidentMapper.mapDtoToEntity(incidentReqDto);

        incident.setCitizen(citizen);
        incident.setStationHead(stationHead);

        incident.setStatus(IncidentStatus.PENDING);
        incident.setReportedDate(LocalDateTime.now());

        Incident savedIncident = incidentRepository.save(incident);

        String firNo =
                "FIR" +
                        java.time.Year.now().getValue() +
                        String.format("%03d", savedIncident.getIncidentId());

        savedIncident.setFIRNo(firNo);

        savedIncident = incidentRepository.save(savedIncident);

        return IncidentMapper.mapEntityToDto(savedIncident);
    }

    public List<IncidentResDto> getAll(int page, int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Incident> list = incidentRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(IncidentMapper::mapEntityToDto)
                .toList();
    }
    public List<IncidentResDto> getByStatus(
            String status,
            int page,
            int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Incident> list = incidentRepository
                        .getByStatus(status,pageable)
                        .getContent();

        return list.stream()
                .map(IncidentMapper::mapEntityToDto)
                .toList();
    }

    public List<IncidentResDto> getByStationHeadId(
            long stationHeadId,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        List<Incident> list =
                incidentRepository
                        .getByStationHeadId(
                                stationHeadId,
                                pageable
                        )
                        .getContent();

        return list.stream()
                .map(IncidentMapper::mapEntityToDto)
                .toList();

    }

    public List<String> countIncidentsByStatus(
            int page,
            int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Object[]> list =
                incidentRepository
                        .countIncidentsByStatus(pageable)
                        .getContent();

        return list.stream()
                .map(obj -> obj[0] + " : " + obj[1])
                .toList();
    }


    public IncidentResDto getById(long id){

        Incident incident = incidentRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident Id Invalid"));

        return IncidentMapper.mapEntityToDto(incident);
    }
    public List<String> countIncidentsByType(
            int page,
            int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Object[]> list =
                incidentRepository
                        .countIncidentsByType(pageable)
                        .getContent();

        return list.stream()
                .map(obj -> obj[0] + " : " + obj[1])
                .toList();
    }

    public List<IncidentResDto> getIncidentsByOfficer(
            int officerId,
            int page,
            int size){

        Pageable pageable =
                PageRequest.of(page,size);

        List<Incident> list =
                incidentRepository
                        .getIncidentsByOfficer(
                                officerId,
                                pageable)
                        .getContent();

        return list.stream()
                .map(IncidentMapper::mapEntityToDto)
                .toList();
    }

    public void update(long id, IncidentReqDto incidentReqDto){

        Incident incidentDB = incidentRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident Id Invalid"));

        incidentDB.setFIRNo(incidentReqDto.FIRNo());
        incidentDB.setTitle(incidentReqDto.title());
        incidentDB.setDescription(incidentReqDto.description());
        incidentDB.setIncidentType(incidentReqDto.incidentType());
        incidentDB.setLocation(incidentReqDto.location());

        incidentRepository.save(incidentDB);
    }
    public void updateStatus(long id, IncidentStatus status) {

        Incident incident = incidentRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Incident not found"));

        incident.setStatus(status);

        incidentRepository.save(incident);
    }

    public void delete(long id){

        Incident incident = incidentRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident Id Invalid"));

        incident.setActive(false);

        incidentRepository.save(incident);
    }

    public List<IncidentResDto> getByCitizenId(
            long citizenId,
            int page,
            int size){

        Pageable pageable =
                PageRequest.of(page,size);

        List<Incident> list =
                incidentRepository
                        .getByCitizenId(
                                citizenId,
                                pageable)
                        .getContent();

        return list.stream()
                .map(IncidentMapper::mapEntityToDto)
                .toList();
    }





}
