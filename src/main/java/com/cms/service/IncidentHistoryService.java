package com.cms.service;
import com.cms.dto.request.IncidentHistoryReqDto;
import com.cms.dto.response.IncidentHistoryResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentHistoryMapper;
import com.cms.model.Incident;
import com.cms.model.IncidentHistory;
import com.cms.repository.IncidentHistoryRepository;
import com.cms.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentHistoryService {

    private final IncidentHistoryRepository incidentHistoryRepository;
    private final IncidentRepository incidentRepository;

    public IncidentHistoryResDto add(
            IncidentHistoryReqDto dto){

        Incident incident = incidentRepository
                .fetchById(dto.incidentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid Incident Id"));

        IncidentHistory history =
                IncidentHistoryMapper.mapDtoToEntity(dto);

        history.setIncident(incident);

        history = incidentHistoryRepository.save(history);

        return IncidentHistoryMapper.mapEntityToDto(history);
    }

    public List<IncidentHistoryResDto> getAll(
            int page,
            int size){

        Pageable pageable = PageRequest.of(page,size);

        List<IncidentHistory> list =
                incidentHistoryRepository
                        .fetchAll(pageable)
                        .getContent();

        return list.stream()
                .map(IncidentHistoryMapper::mapEntityToDto)
                .toList();
    }

    public IncidentHistoryResDto getById(int id){

        IncidentHistory history =
                incidentHistoryRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Invalid History Id"));

        return IncidentHistoryMapper.mapEntityToDto(history);
    }

    public List<IncidentHistoryResDto> getHistoryByIncident(int incidentId){

        return incidentHistoryRepository
                .getHistoryByIncident(incidentId)
                .stream()
                .map(IncidentHistoryMapper::mapEntityToDto)
                .toList();
    }

    public void update(
            int id,
            IncidentHistoryReqDto dto){

        IncidentHistory historyDB =
                incidentHistoryRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Invalid History Id"));

        Incident incident = incidentRepository
                .fetchById(dto.incidentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid Incident Id"));

        historyDB.setOldStatus(dto.oldStatus());
        historyDB.setNewStatus(dto.newStatus());
        historyDB.setRemarks(dto.remarks());
        historyDB.setIncident(incident);

        incidentHistoryRepository.save(historyDB);
    }

    public void delete(int id){

        IncidentHistory history =
                incidentHistoryRepository
                        .fetchById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Invalid History Id"));

        incidentHistoryRepository.delete(history);
    }

}
