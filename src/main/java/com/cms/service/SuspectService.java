package com.cms.service;

import com.cms.dto.request.SuspectReqDto;
import com.cms.dto.response.SuspectResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.SuspectMapper;
import com.cms.model.Suspect;
import com.cms.repository.SuspectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SuspectService {

    private final SuspectRepository suspectRepository;

    public SuspectResDto add(SuspectReqDto suspectReqDto) {

        Suspect suspect = SuspectMapper.mapDtoToEntity(suspectReqDto);
        suspect.setActive(true);

        Suspect savedSuspect = suspectRepository.save(suspect);

        return SuspectMapper.mapEntityToDto(savedSuspect);
    }

    public List<SuspectResDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Suspect> list = suspectRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(SuspectMapper::mapEntityToDto)
                .toList();
    }

    public SuspectResDto getById(long id) {

        Suspect suspect = suspectRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Suspect Id Invalid"));

        return SuspectMapper.mapEntityToDto(suspect);
    }

    public List<SuspectResDto> searchSuspects(String query, String type) {

        if (query == null || query.trim().isEmpty()) {
            return getAll(0, 100);
        }

        List<Suspect> list = switch (type.toUpperCase()) {
            case "ALIAS" -> suspectRepository.searchByAlias(query);
            case "MARKS" -> suspectRepository.searchByIdentifyingMarks(query);
            default -> suspectRepository.searchByName(query);
        };

        return list.stream()
                .map(SuspectMapper::mapEntityToDto)
                .toList();
    }

    public void update(long id, SuspectReqDto suspectReqDto) {

        Suspect suspectDB = suspectRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Suspect Id Invalid"));

        suspectDB.setName(suspectReqDto.name());
        suspectDB.setAlias(suspectReqDto.alias());
        suspectDB.setIdentifyingMarks(suspectReqDto.identifyingMarks());
        suspectDB.setPastCrimes(suspectReqDto.pastCrimes());
        suspectDB.setLastKnownLocation(suspectReqDto.lastKnownLocation());
        suspectDB.setStatus(suspectReqDto.status());

        suspectRepository.save(suspectDB);
    }

    public void delete(long id) {

        Suspect suspect = suspectRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Suspect Id Invalid"));

        suspect.setActive(false);

        suspectRepository.save(suspect);
    }
}