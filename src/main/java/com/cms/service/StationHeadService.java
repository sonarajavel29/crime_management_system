package com.cms.service;
import com.cms.dto.request.StationHeadReqDto;
import com.cms.dto.response.StationHeadResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.StationHeadMapper;
import com.cms.model.Station;
import com.cms.model.StationHead;
import com.cms.model.User;
import com.cms.repository.StationHeadRepository;
import com.cms.repository.StationRepository;
import com.cms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StationHeadService {

    private final StationHeadRepository stationHeadRepository;
    private final UserRepository userRepository;
    private final StationRepository stationRepository;

    public StationHeadResDto add(StationHeadReqDto stationHeadReqDto) {

        User user = userRepository.fetchById(stationHeadReqDto.userId())
                .orElseThrow(() -> new RuntimeException("Invalid User Id"));

        Station station = stationRepository.fetchById(stationHeadReqDto.stationId())
                .orElseThrow(() -> new RuntimeException("Invalid Station Id"));

        StationHead stationHead =
                StationHeadMapper.mapDtoToEntity(stationHeadReqDto);

        stationHead.setJoinDate(LocalDate.now());

        stationHead.setUser(user);
        stationHead.setStation(station);

        StationHead saved = stationHeadRepository.save(stationHead);

        return StationHeadMapper.mapEntityToDto(saved);
    }

    public List<StationHeadResDto> getAll(int page, int size) {

        Pageable pageable =  PageRequest.of(page,size);

        List<StationHead> list =
                stationHeadRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(StationHeadMapper::mapEntityToDto)
                .toList();
    }

    public StationHeadResDto getById(long id) {

        StationHead stationHead =
                stationHeadRepository.fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Station Head Id"));

        return StationHeadMapper.mapEntityToDto(stationHead);
    }

    public StationHeadResDto getByUsername(String username) {

        StationHead stationHead = stationHeadRepository
                .findByUserUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Station Head profile not found"
                        )
                );

        return StationHeadMapper.mapEntityToDto(
                stationHead
        );
    }

    public void update(long id,
                       StationHeadReqDto stationHeadReqDto) {

        StationHead stationHeadDB =
                stationHeadRepository.fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Station Head Id"));

        User user = userRepository.fetchById(stationHeadReqDto.userId())
                .orElseThrow(() -> new RuntimeException("Invalid User Id"));

        Station station = stationRepository.fetchById(stationHeadReqDto.stationId())
                .orElseThrow(() -> new RuntimeException("Invalid Station Id"));

        stationHeadDB.setStPhone(stationHeadReqDto.stPhone());
        stationHeadDB.setUser(user);
        stationHeadDB.setStation(station);

        stationHeadRepository.save(stationHeadDB);
    }

    public void delete(long id) {

        StationHead stationHead =
                stationHeadRepository.fetchById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Station Head Id"));

        stationHead.setActive(false);
        stationHeadRepository.save(stationHead);
    }
}




