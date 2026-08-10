package com.cms.service;


import com.cms.dto.request.OfficerReqDto;
import com.cms.dto.response.OfficerResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.OfficerMapper;
import com.cms.model.Officer;
import com.cms.model.Station;
import com.cms.model.User;
import com.cms.repository.OfficerRepository;
import com.cms.repository.StationRepository;
import com.cms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class OfficerService {

    private final OfficerRepository officerRepository;
    private final UserRepository userRepository;
    private final StationRepository stationRepository;

    public OfficerResDto add(OfficerReqDto officerReqDto) {

        Officer officer = OfficerMapper.mapDtoToEntity(officerReqDto);

        User user = userRepository.fetchById(officerReqDto.userId())
                .orElseThrow(() -> new RuntimeException("Invalid User Id"));

        Station station = stationRepository.fetchById(officerReqDto.stationId())
                .orElseThrow(() -> new RuntimeException("Invalid Station Id"));

        officer.setUser(user);
        officer.setStation(station);

        Officer savedOfficer = officerRepository.save(officer);

        return OfficerMapper.mapEntityToDto(savedOfficer);
    }
    public List<OfficerResDto> getAll(int page, int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Officer> list = officerRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(OfficerMapper::mapEntityToDto)
                .toList();
    }

    public OfficerResDto getById(long id){

        Officer officer = officerRepository.fetchById(id)
                .orElseThrow(() -> new RuntimeException("Officer Id Invalid"));

        return OfficerMapper.mapEntityToDto(officer);
    }

    public List<OfficerResDto> getOfficersByStationHead(int stationHeadId){

        return officerRepository
                .getOfficersByStationHead(stationHeadId)
                .stream()
                .map(OfficerMapper::mapEntityToDto)
                .toList();
    }

    public OfficerResDto getByUsername(String username) {

        Officer officer = officerRepository
                .findByUserUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Officer profile not found"
                        )
                );

        return OfficerMapper.mapEntityToDto(officer);
    }

    public void update(long id, OfficerReqDto dto) {

        Officer officerDB = officerRepository.fetchById((int) id)
                .orElseThrow(() ->
                        new RuntimeException("Invalid Officer Id"));

        User user = userRepository.fetchById(dto.userId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid User Id"));

        Station station = stationRepository.fetchById(dto.stationId())
                .orElseThrow(() ->
                        new RuntimeException("Invalid Station Id"));

        officerDB.setBadgeNo(dto.badgeNo());
        officerDB.setDepartment(dto.department());
        officerDB.setOfficerRank(dto.officerRank());

        officerDB.setUser(user);
        officerDB.setStation(station);

        officerRepository.save(officerDB);
    }
    public void delete(long id) {

        Officer officer = officerRepository.fetchById((int) id)
                .orElseThrow(() ->
                        new RuntimeException("Invalid Officer Id"));

        officer.setActive(false);

        officerRepository.save(officer);
    }

}
